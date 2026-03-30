/**
 * E-Commerce Shop - Main JavaScript
 */

document.addEventListener('DOMContentLoaded', function() {
    
    // Auto-hide alerts after 5 seconds
    const alerts = document.querySelectorAll('.alert');
    alerts.forEach(function(alert) {
        setTimeout(function() {
            alert.style.transition = 'opacity 0.5s';
            alert.style.opacity = '0';
            setTimeout(function() {
                alert.remove();
            }, 500);
        }, 5000);
    });

    // Confirm dialog for remove actions
    const removeForms = document.querySelectorAll('.remove-form');
    removeForms.forEach(function(form) {
        form.addEventListener('submit', function(e) {
            if (!confirm('Are you sure you want to remove this item?')) {
                e.preventDefault();
            }
        });
    });

    // Confirm dialog for clear cart
    const clearCartForm = document.querySelector('form[action*="/cart/clear"]');
    if (clearCartForm) {
        clearCartForm.addEventListener('submit', function(e) {
            if (!confirm('Are you sure you want to clear the entire cart?')) {
                e.preventDefault();
            }
        });
    }

    // Quantity input validation
    const quantityInputs = document.querySelectorAll('input[type="number"][name="quantity"]');
    quantityInputs.forEach(function(input) {
        input.addEventListener('change', function() {
            let value = parseInt(this.value);
            const min = parseInt(this.min) || 1;
            const max = parseInt(this.max) || 99;
            
            if (value < min) {
                this.value = min;
            } else if (value > max) {
                this.value = max;
            }
        });
    });

    // Add to cart animation
    const addToCartForms = document.querySelectorAll('.add-to-cart-form');
    addToCartForms.forEach(function(form) {
        form.addEventListener('submit', function(e) {
            const button = form.querySelector('button[type="submit"]');
            if (button) {
                button.textContent = 'Adding...';
                button.disabled = true;
            }
        });
    });

    // Form validation for checkout
    const checkoutForm = document.querySelector('.checkout-form');
    if (checkoutForm) {
        checkoutForm.addEventListener('submit', function(e) {
            const requiredFields = checkoutForm.querySelectorAll('[required]');
            let isValid = true;
            
            requiredFields.forEach(function(field) {
                if (!field.value.trim()) {
                    isValid = false;
                    field.classList.add('input-error');
                } else {
                    field.classList.remove('input-error');
                }
                
                // Email validation
                if (field.type === 'email' && field.value) {
                    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
                    if (!emailRegex.test(field.value)) {
                        isValid = false;
                        field.classList.add('input-error');
                    }
                }
            });
            
            if (!isValid) {
                e.preventDefault();
                alert('Please fill in all required fields correctly.');
            }
        });
    }

    // Clear input error on focus
    const inputFields = document.querySelectorAll('input, textarea');
    inputFields.forEach(function(input) {
        input.addEventListener('focus', function() {
            this.classList.remove('input-error');
        });
    });

    // Search form auto-submit on Enter (optional)
    const searchInput = document.querySelector('#keyword');
    if (searchInput) {
        searchInput.addEventListener('keypress', function(e) {
            if (e.key === 'Enter') {
                const form = this.closest('form');
                if (form) {
                    form.submit();
                }
            }
        });
    }

    // Cart count update via AJAX (if needed)
    window.updateCartCount = function() {
        fetch('/cart/count')
            .then(response => response.json())
            .then(data => {
                const badges = document.querySelectorAll('.cart-badge');
                badges.forEach(badge => {
                    if (data.count > 0) {
                        badge.textContent = data.count;
                        badge.style.display = 'inline';
                    } else {
                        badge.style.display = 'none';
                    }
                });
            })
            .catch(error => console.error('Error fetching cart count:', error));
    };

    // Initialize cart count on page load
    updateCartCount();

    // Console log for debugging
    console.log('E-Commerce Shop initialized');
});
