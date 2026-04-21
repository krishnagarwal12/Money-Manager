import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import DailyChart from "../components/DailyChart";
import api from "../services/api";

const initialForm = {
  type: "EXPENSE",
  amount: "",
  category: "",
  note: "",
  transactionDate: new Date().toISOString().split("T")[0]
};

function DashboardPage() {
  const [transactions, setTransactions] = useState([]);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);
  const [summary, setSummary] = useState({
    totalExpense: 0,
    totalIncome: 0,
    totalBalanceAdded: 0,
    netChange: 0
  });
  const [form, setForm] = useState(initialForm);
  const navigate = useNavigate();
  const fullName = localStorage.getItem("fullName");

  const loadData = async () => {
    setError("");
    const [txRes, sumRes] = await Promise.all([api.get("/transactions"), api.get("/transactions/summary/daily")]);
    setTransactions(txRes.data || []);
    setSummary(sumRes.data || { totalExpense: 0, totalIncome: 0, totalBalanceAdded: 0, netChange: 0 });
  };

  useEffect(() => {
    setLoading(true);
    loadData()
      .catch((err) => {
        const status = err?.response?.status;
        if (status === 401 || status === 403) {
          localStorage.clear();
          navigate("/login");
          return;
        }
        setError("Could not load dashboard data. Please check backend server and try again.");
      })
      .finally(() => setLoading(false));
  }, []);

  const handleSubmit = async (e) => {
    e.preventDefault();
    await api.post("/transactions", { ...form, amount: Number(form.amount) });
    setForm(initialForm);
    await loadData();
  };

  const logout = () => {
    localStorage.clear();
    navigate("/login");
  };

  return (
    <div className="container py-4">
      {error && <div className="alert alert-danger">{error}</div>}
      <div className="d-flex justify-content-between align-items-center mb-4">
        <div>
          <h3>Welcome, {fullName}</h3>
          <p className="text-muted mb-0">Track your balance, income and daily expenses</p>
        </div>
        <button className="btn btn-outline-secondary" onClick={logout}>Logout</button>
      </div>

      <div className="row g-3 mb-3">
        <div className="col-md-3"><div className="metric-card">Expense: {summary.totalExpense}</div></div>
        <div className="col-md-3"><div className="metric-card">Income: {summary.totalIncome}</div></div>
        <div className="col-md-3"><div className="metric-card">Balance Added: {summary.totalBalanceAdded}</div></div>
        <div className="col-md-3"><div className="metric-card">Net Today: {summary.netChange}</div></div>
      </div>

      <div className="card p-3 shadow-sm mb-3">
        <h5 className="mb-3">Add Transaction</h5>
        <form className="row g-2" onSubmit={handleSubmit}>
          <div className="col-md-2">
            <select className="form-select" value={form.type} onChange={(e) => setForm({ ...form, type: e.target.value })}>
              <option value="EXPENSE">Expense</option>
              <option value="INCOME">Income</option>
              <option value="BALANCE">Balance</option>
            </select>
          </div>
          <div className="col-md-2">
            <input type="number" step="0.01" className="form-control" placeholder="Amount" value={form.amount}
                   onChange={(e) => setForm({ ...form, amount: e.target.value })} required />
          </div>
          <div className="col-md-2">
            <input className="form-control" placeholder="Category" value={form.category}
                   onChange={(e) => setForm({ ...form, category: e.target.value })} required />
          </div>
          <div className="col-md-3">
            <input className="form-control" placeholder="Note" value={form.note}
                   onChange={(e) => setForm({ ...form, note: e.target.value })} />
          </div>
          <div className="col-md-2">
            <input type="date" className="form-control" value={form.transactionDate}
                   onChange={(e) => setForm({ ...form, transactionDate: e.target.value })} />
          </div>
          <div className="col-md-1 d-grid">
            <button className="btn btn-primary" type="submit">Add</button>
          </div>
        </form>
      </div>

      <DailyChart summary={summary} />

      <div className="card p-3 shadow-sm mt-3">
        <h5>Recent Transactions</h5>
        {loading && <p className="text-muted">Loading...</p>}
        <div className="table-responsive">
          <table className="table table-striped mt-2">
            <thead>
              <tr>
                <th>Date</th>
                <th>Type</th>
                <th>Amount</th>
                <th>Category</th>
                <th>Note</th>
              </tr>
            </thead>
            <tbody>
              {transactions.map((tx) => (
                <tr key={tx.id}>
                  <td>{tx.transactionDate}</td>
                  <td>{tx.type}</td>
                  <td>{tx.amount}</td>
                  <td>{tx.category}</td>
                  <td>{tx.note}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}

export default DashboardPage;
