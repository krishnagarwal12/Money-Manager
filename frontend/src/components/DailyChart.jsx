import { useMemo } from "react";

function DailyChart({ summary }) {
  const maxValue = useMemo(() => {
    return Math.max(summary.totalExpense, summary.totalIncome, summary.totalBalanceAdded, 1);
  }, [summary]);

  const bars = [
    { label: "Expense", value: summary.totalExpense, color: "#dc3545" },
    { label: "Income", value: summary.totalIncome, color: "#198754" },
    { label: "Balance Added", value: summary.totalBalanceAdded, color: "#0d6efd" }
  ];

  return (
    <div className="card p-3 mt-3 shadow-sm">
      <h5>Daily Spend Graph</h5>
      {bars.map((bar) => (
        <div className="mb-2" key={bar.label}>
          <div className="d-flex justify-content-between">
            <span>{bar.label}</span>
            <span>{bar.value}</span>
          </div>
          <div className="chart-track">
            <div
              className="chart-fill"
              style={{ width: `${(Number(bar.value) / Number(maxValue)) * 100}%`, backgroundColor: bar.color }}
            />
          </div>
        </div>
      ))}
    </div>
  );
}

export default DailyChart;
