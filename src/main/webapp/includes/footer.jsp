    </div><!-- /page-body -->
</div><!-- /main-content -->
</div><!-- /wrapper -->

<script>
// ── Modal helpers ──────────────────────────────────────────────
function showModal(id) {
    document.getElementById(id).classList.add('show');
    document.body.style.overflow = 'hidden';
}
function hideModal(id) {
    document.getElementById(id).classList.remove('show');
    document.body.style.overflow = '';
}

// Close modal on backdrop click
document.addEventListener('DOMContentLoaded', function() {
    document.querySelectorAll('.modal-backdrop').forEach(function(m) {
        m.addEventListener('click', function(e) {
            if (e.target === m) {
                m.classList.remove('show');
                document.body.style.overflow = '';
            }
        });
    });

    // Close on Escape key
    document.addEventListener('keydown', function(e) {
        if (e.key === 'Escape') {
            document.querySelectorAll('.modal-backdrop.show').forEach(function(m) {
                m.classList.remove('show');
                document.body.style.overflow = '';
            });
        }
    });
});

// ── Confirm delete ─────────────────────────────────────────────
function confirmDelete(form) {
    if (confirm('Are you sure you want to delete this record?\nThis action cannot be undone.')) {
        form.submit();
    }
}
</script>
</body>
</html>
