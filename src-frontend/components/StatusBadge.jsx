import React from 'react';

export default function StatusBadge({ status }) {
  if (status === undefined || status === null) return null;

  const text =
    typeof status === 'boolean'
      ? (status ? 'Active' : 'Inactive')
      : String(status);

  const cls = `badge badge-${text.toLowerCase()}`;

  return (
    <span className={cls}>
      {text}
    </span>
  );
}