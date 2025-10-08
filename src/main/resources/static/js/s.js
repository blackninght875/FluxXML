function previewLastId() {
      fetch('/migracion/lastIdPreview')
          .then(response => {
              if (!response.ok) {
                  throw new Error('Network response was not ok');
              }
              return response.json();
          })
          .then(data => {
              if (data.error) {
                  alert('Error: ' + data.error);
              } else {
                  const previewContent = `ID: ${data.id}\n\n--- XML Contenido ---\n${data.contenidoXml}`;
                  alert(previewContent);
              }
          })
          .catch(error => {
              console.error('Error fetching last ID preview:', error);
              alert('No se pudo obtener la vista previa. Verifique la consola para más detalles.');
          });
  }

  function submitEnvForm(env) {
      document.getElementById('selected-env-input').value = env;
      document.getElementById('env-form').submit();
  }

  // Accesibilidad: anunciar cambios de archivo seleccionado
  (function(){
    const file = document.getElementById('csvFile');
    if (!file) return;
    const announce = (msg) => {
      let live = document.getElementById('live');
      if (!live) {
        live = document.createElement('div');
        live.id = 'live';
        live.className = 'sr-only';
        live.setAttribute('aria-live', 'polite');
        document.body.appendChild(live);
      }
      live.textContent = msg;
    };
    file.addEventListener('change', (e) => {
      const name = e.target.files?.[0]?.name || 'ningún archivo';
      announce('Archivo seleccionado: ' + name);
    });
  })();