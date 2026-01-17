(function () {
  // Toggle de senha
  document.querySelectorAll('[data-toggle="password"]').forEach(function(btn){
    btn.addEventListener('click', function(){
      const targetSel = btn.getAttribute('data-target');
      const input = document.querySelector(targetSel);
      if(!input) return;
      const type = input.getAttribute('type') === 'password' ? 'text':'password';
      input.setAttribute('type', type);
      btn.setAttribute('aria-pressed', type === 'text' ? 'true':'false');
    });
  });

  // Auto-dismiss alerts
  setTimeout(function(){
    document.querySelectorAll('.alert').forEach(function(a){
      a.style.transition = 'opacity .4s ease';
      a.style.opacity = '0';
      setTimeout(()=> a.remove(), 400);
    });
  }, 5000);

  // Foco no primeiro input visível
  const first = document.querySelector('input[type="text"], input[type="email"], input[type="password"]');
  if (first) first.focus();
})();