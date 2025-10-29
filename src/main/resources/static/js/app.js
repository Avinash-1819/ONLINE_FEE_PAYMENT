// Enhanced JavaScript for Online Fee Payment System

// Initialize when DOM is loaded
document.addEventListener('DOMContentLoaded', function() {
    initializeApp();
});

function initializeApp() {
    // Add fade-in animation to all cards
    const cards = document.querySelectorAll('.card-glass, .stat-card, .login-card');
    cards.forEach((card, index) => {
        card.style.animationDelay = `${index * 0.1}s`;
        card.classList.add('fade-in');
    });

    // Initialize tooltips
    const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
    tooltipTriggerList.map(function (tooltipTriggerEl) {
        return new bootstrap.Tooltip(tooltipTriggerEl);
    });

    // Initialize form validation
    initializeFormValidation();
    
    // Initialize payment processing
    initializePaymentHandlers();
    
    // Initialize charts if on dashboard
    if (document.getElementById('paymentChart')) {
        initializeCharts();
    }
    
    // Initialize data tables
    initializeDataTables();
}

// Form Validation
function initializeFormValidation() {
    const forms = document.querySelectorAll('.needs-validation');
    
    forms.forEach(form => {
        form.addEventListener('submit', function(event) {
            if (!form.checkValidity()) {
                event.preventDefault();
                event.stopPropagation();
                showToast('Please fill in all required fields', 'error');
            }
            form.classList.add('was-validated');
        });
    });

    // Real-time validation
    const inputs = document.querySelectorAll('input, select, textarea');
    inputs.forEach(input => {
        input.addEventListener('blur', function() {
            validateField(this);
        });
    });
}

function validateField(field) {
    const value = field.value.trim();
    const type = field.type;
    const required = field.hasAttribute('required');
    
    let isValid = true;
    let message = '';
    
    if (required && !value) {
        isValid = false;
        message = 'This field is required';
    } else if (type === 'email' && value && !isValidEmail(value)) {
        isValid = false;
        message = 'Please enter a valid email address';
    } else if (field.name === 'password' && value && value.length < 6) {
        isValid = false;
        message = 'Password must be at least 6 characters';
    }
    
    updateFieldValidation(field, isValid, message);
    return isValid;
}

function updateFieldValidation(field, isValid, message) {
    const feedback = field.parentNode.querySelector('.invalid-feedback') || 
                    field.parentNode.querySelector('.valid-feedback');
    
    if (isValid) {
        field.classList.remove('is-invalid');
        field.classList.add('is-valid');
        if (feedback) feedback.textContent = 'Looks good!';
    } else {
        field.classList.remove('is-valid');
        field.classList.add('is-invalid');
        if (feedback) feedback.textContent = message;
    }
}

function isValidEmail(email) {
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return emailRegex.test(email);
}

// Payment Processing
function initializePaymentHandlers() {
    const paymentForms = document.querySelectorAll('.payment-form');
    
    paymentForms.forEach(form => {
        form.addEventListener('submit', function(event) {
            event.preventDefault();
            processPayment(this);
        });
    });
}

function processPayment(form) {
    const formData = new FormData(form);
    const amount = formData.get('amount');
    const feeId = formData.get('feeId');
    
    // Show loading state
    showPaymentLoader();
    
    // Simulate payment processing
    setTimeout(() => {
        const success = Math.random() > 0.2; // 80% success rate
        
        if (success) {
            handlePaymentSuccess(amount, feeId);
        } else {
            handlePaymentFailure();
        }
    }, 3000);
}

function showPaymentLoader() {
    const modal = new bootstrap.Modal(document.getElementById('paymentModal') || createPaymentModal());
    modal.show();
    
    const modalBody = document.querySelector('#paymentModal .modal-body');
    modalBody.innerHTML = `
        <div class="text-center">
            <div class="spinner mb-3"></div>
            <h5>Processing Payment...</h5>
            <p class="text-muted">Please wait while we process your payment securely.</p>
            <div class="progress">
                <div class="progress-bar progress-bar-striped progress-bar-animated" 
                     role="progressbar" style="width: 100%"></div>
            </div>
        </div>
    `;
}

function handlePaymentSuccess(amount, feeId) {
    const modalBody = document.querySelector('#paymentModal .modal-body');
    const transactionId = 'TXN' + Date.now();
    
    modalBody.innerHTML = `
        <div class="text-center">
            <div class="text-success mb-3">
                <i class="fas fa-check-circle" style="font-size: 4rem;"></i>
            </div>
            <h4 class="text-success">Payment Successful!</h4>
            <p class="mb-3">Your payment of <strong>₹${amount}</strong> has been processed successfully.</p>
            <div class="alert alert-success">
                <strong>Transaction ID:</strong> ${transactionId}
            </div>
            <button type="button" class="btn btn-main me-2" onclick="downloadReceipt('${transactionId}')">
                <i class="fas fa-download"></i> Download Receipt
            </button>
            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
        </div>
    `;
    
    showToast('Payment completed successfully!', 'success');
    
    // Update UI
    setTimeout(() => {
        location.reload();
    }, 3000);
}

function handlePaymentFailure() {
    const modalBody = document.querySelector('#paymentModal .modal-body');
    
    modalBody.innerHTML = `
        <div class="text-center">
            <div class="text-danger mb-3">
                <i class="fas fa-times-circle" style="font-size: 4rem;"></i>
            </div>
            <h4 class="text-danger">Payment Failed!</h4>
            <p class="mb-3">We couldn't process your payment. Please try again.</p>
            <div class="alert alert-danger">
                <strong>Error:</strong> Transaction declined by bank
            </div>
            <button type="button" class="btn btn-main me-2" onclick="retryPayment()">
                <i class="fas fa-redo"></i> Try Again
            </button>
            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
        </div>
    `;
    
    showToast('Payment failed. Please try again.', 'error');
}

function createPaymentModal() {
    const modal = document.createElement('div');
    modal.className = 'modal fade';
    modal.id = 'paymentModal';
    modal.innerHTML = `
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">Payment Processing</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body"></div>
            </div>
        </div>
    `;
    document.body.appendChild(modal);
    return modal;
}

function retryPayment() {
    const modal = bootstrap.Modal.getInstance(document.getElementById('paymentModal'));
    modal.hide();
    
    setTimeout(() => {
        const lastForm = document.querySelector('.payment-form');
        if (lastForm) {
            processPayment(lastForm);
        }
    }, 500);
}

function downloadReceipt(transactionId) {
    showToast('Generating receipt...', 'info');
    
    // Simulate receipt generation
    setTimeout(() => {
        const link = document.createElement('a');
        link.href = `/api/receipts/download/${transactionId}`;
        link.download = `receipt_${transactionId}.pdf`;
        link.click();
        
        showToast('Receipt downloaded successfully!', 'success');
    }, 1000);
}

// Charts Initialization
function initializeCharts() {
    // Payment Trends Chart
    const paymentCtx = document.getElementById('paymentChart');
    if (paymentCtx) {
        new Chart(paymentCtx, {
            type: 'line',
            data: {
                labels: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun'],
                datasets: [{
                    label: 'Payments',
                    data: [12000, 19000, 15000, 25000, 22000, 30000],
                    borderColor: '#4e54c8',
                    backgroundColor: 'rgba(78, 84, 200, 0.1)',
                    tension: 0.4,
                    fill: true
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        display: false
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true,
                        ticks: {
                            callback: function(value) {
                                return '₹' + value.toLocaleString();
                            }
                        }
                    }
                }
            }
        });
    }
    
    // Fee Categories Chart
    const categoryCtx = document.getElementById('categoryChart');
    if (categoryCtx) {
        new Chart(categoryCtx, {
            type: 'doughnut',
            data: {
                labels: ['Tuition Fee', 'Library Fee', 'Lab Fee', 'Sports Fee'],
                datasets: [{
                    data: [45000, 5000, 8000, 2000],
                    backgroundColor: [
                        '#4e54c8',
                        '#8f94fb',
                        '#00c9a7',
                        '#ffc107'
                    ]
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        position: 'bottom'
                    }
                }
            }
        });
    }
    
    // Payment Status Chart
    const statusCtx = document.getElementById('statusChart');
    if (statusCtx) {
        new Chart(statusCtx, {
            type: 'bar',
            data: {
                labels: ['Paid', 'Pending', 'Overdue'],
                datasets: [{
                    label: 'Count',
                    data: [150, 45, 12],
                    backgroundColor: [
                        '#28a745',
                        '#ffc107',
                        '#dc3545'
                    ]
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        display: false
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true
                    }
                }
            }
        });
    }
}

// Data Tables
function initializeDataTables() {
    const tables = document.querySelectorAll('.data-table');
    
    tables.forEach(table => {
        // Add search functionality
        addTableSearch(table);
        
        // Add sorting
        addTableSorting(table);
        
        // Add pagination
        addTablePagination(table);
    });
}

function addTableSearch(table) {
    const searchInput = table.parentNode.querySelector('.table-search');
    if (!searchInput) return;
    
    searchInput.addEventListener('input', function() {
        const searchTerm = this.value.toLowerCase();
        const rows = table.querySelectorAll('tbody tr');
        
        rows.forEach(row => {
            const text = row.textContent.toLowerCase();
            row.style.display = text.includes(searchTerm) ? '' : 'none';
        });
    });
}

function addTableSorting(table) {
    const headers = table.querySelectorAll('thead th[data-sort]');
    
    headers.forEach(header => {
        header.style.cursor = 'pointer';
        header.innerHTML += ' <i class="fas fa-sort"></i>';
        
        header.addEventListener('click', function() {
            const column = this.dataset.sort;
            const rows = Array.from(table.querySelectorAll('tbody tr'));
            const isAsc = this.classList.contains('sort-asc');
            
            // Reset all headers
            headers.forEach(h => h.classList.remove('sort-asc', 'sort-desc'));
            
            // Sort rows
            rows.sort((a, b) => {
                const aVal = a.querySelector(`td:nth-child(${this.cellIndex + 1})`).textContent;
                const bVal = b.querySelector(`td:nth-child(${this.cellIndex + 1})`).textContent;
                
                if (isAsc) {
                    return bVal.localeCompare(aVal);
                } else {
                    return aVal.localeCompare(bVal);
                }
            });
            
            // Update table
            const tbody = table.querySelector('tbody');
            rows.forEach(row => tbody.appendChild(row));
            
            // Update header class
            this.classList.add(isAsc ? 'sort-desc' : 'sort-asc');
        });
    });
}

function addTablePagination(table) {
    const rowsPerPage = 10;
    const rows = table.querySelectorAll('tbody tr');
    const totalPages = Math.ceil(rows.length / rowsPerPage);
    
    if (totalPages <= 1) return;
    
    let currentPage = 1;
    
    // Create pagination controls
    const paginationContainer = document.createElement('div');
    paginationContainer.className = 'pagination-container mt-3 d-flex justify-content-center';
    
    const pagination = document.createElement('nav');
    pagination.innerHTML = `
        <ul class="pagination">
            <li class="page-item" id="prevPage">
                <a class="page-link" href="#"><i class="fas fa-chevron-left"></i></a>
            </li>
            <li class="page-item" id="nextPage">
                <a class="page-link" href="#"><i class="fas fa-chevron-right"></i></a>
            </li>
        </ul>
    `;
    
    paginationContainer.appendChild(pagination);
    table.parentNode.appendChild(paginationContainer);
    
    // Show page
    function showPage(page) {
        const start = (page - 1) * rowsPerPage;
        const end = start + rowsPerPage;
        
        rows.forEach((row, index) => {
            row.style.display = (index >= start && index < end) ? '' : 'none';
        });
        
        // Update pagination buttons
        document.getElementById('prevPage').classList.toggle('disabled', page === 1);
        document.getElementById('nextPage').classList.toggle('disabled', page === totalPages);
    }
    
    // Event listeners
    document.getElementById('prevPage').addEventListener('click', function(e) {
        e.preventDefault();
        if (currentPage > 1) {
            currentPage--;
            showPage(currentPage);
        }
    });
    
    document.getElementById('nextPage').addEventListener('click', function(e) {
        e.preventDefault();
        if (currentPage < totalPages) {
            currentPage++;
            showPage(currentPage);
        }
    });
    
    // Initialize
    showPage(1);
}

// Toast Notifications
function showToast(message, type = 'info') {
    const toastContainer = getOrCreateToastContainer();
    
    const toast = document.createElement('div');
    toast.className = `toast align-items-center text-white bg-${getBootstrapColor(type)} border-0`;
    toast.setAttribute('role', 'alert');
    toast.innerHTML = `
        <div class="d-flex">
            <div class="toast-body">
                <i class="fas ${getToastIcon(type)} me-2"></i>
                ${message}
            </div>
            <button type="button" class="btn-close btn-close-white me-2 m-auto" 
                    data-bs-dismiss="toast"></button>
        </div>
    `;
    
    toastContainer.appendChild(toast);
    
    const bsToast = new bootstrap.Toast(toast);
    bsToast.show();
    
    // Remove toast after it's hidden
    toast.addEventListener('hidden.bs.toast', function() {
        toast.remove();
    });
}

function getOrCreateToastContainer() {
    let container = document.getElementById('toast-container');
    if (!container) {
        container = document.createElement('div');
        container.id = 'toast-container';
        container.className = 'toast-container position-fixed top-0 end-0 p-3';
        container.style.zIndex = '1055';
        document.body.appendChild(container);
    }
    return container;
}

function getBootstrapColor(type) {
    const colors = {
        success: 'success',
        error: 'danger',
        warning: 'warning',
        info: 'info'
    };
    return colors[type] || 'info';
}

function getToastIcon(type) {
    const icons = {
        success: 'fa-check-circle',
        error: 'fa-exclamation-circle',
        warning: 'fa-exclamation-triangle',
        info: 'fa-info-circle'
    };
    return icons[type] || 'fa-info-circle';
}

// Export Functions
function exportToCSV(tableId, filename = 'data.csv') {
    const table = document.getElementById(tableId);
    const rows = table.querySelectorAll('tr');
    const csv = [];
    
    rows.forEach(row => {
        const cols = row.querySelectorAll('td, th');
        const rowData = Array.from(cols).map(col => col.textContent.trim());
        csv.push(rowData.join(','));
    });
    
    downloadFile(csv.join('\n'), filename, 'text/csv');
    showToast('Data exported to CSV successfully!', 'success');
}

function exportToPDF(elementId, filename = 'report.pdf') {
    showToast('Generating PDF...', 'info');
    
    // Simulate PDF generation
    setTimeout(() => {
        showToast('PDF generated successfully!', 'success');
    }, 2000);
}

function downloadFile(content, filename, contentType) {
    const blob = new Blob([content], { type: contentType });
    const url = window.URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.href = url;
    link.download = filename;
    link.click();
    window.URL.revokeObjectURL(url);
}

// Utility Functions
function formatCurrency(amount) {
    return new Intl.NumberFormat('en-IN', {
        style: 'currency',
        currency: 'INR'
    }).format(amount);
}

function formatDate(date) {
    return new Intl.DateTimeFormat('en-IN', {
        year: 'numeric',
        month: 'short',
        day: 'numeric'
    }).format(new Date(date));
}

// Dark Mode Toggle (Optional)
function toggleDarkMode() {
    document.body.classList.toggle('dark-mode');
    const isDark = document.body.classList.contains('dark-mode');
    localStorage.setItem('darkMode', isDark);
}

// Initialize dark mode from localStorage
if (localStorage.getItem('darkMode') === 'true') {
    document.body.classList.add('dark-mode');
}