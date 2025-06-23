document.getElementById('searchForm').addEventListener('submit', function(e) {
    e.preventDefault();
});

document.getElementById('searchInput').addEventListener('input', function() {
    const filter = this.value.toLowerCase();

    document.querySelectorAll('.card-cell').forEach(cell => {
        const text = cell.textContent.toLowerCase();
        const displayValue = text.includes(filter) ? 'block' : 'none';
        cell.style.setProperty('display', displayValue, 'important');
    });
});