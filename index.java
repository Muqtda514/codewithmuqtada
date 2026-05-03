 // Page switching logic (8 pages)
    const pages = document.querySelectorAll('.page');
    const navButtons = document.querySelectorAll('.nav-link');

    function activatePage(pageId) {
      // hide all pages
      pages.forEach(page => {
        page.classList.remove('active-page');
      });
      const targetPage = document.getElementById(pageId);
      if (targetPage) targetPage.classList.add('active-page');

      // update active button style
      navButtons.forEach(btn => {
        const btnPage = btn.getAttribute('data-page');
        if (btnPage === pageId) {
          btn.classList.add('active');
        } else {
          btn.classList.remove('active');
        }
      });
      // optional scroll to top of container
      window.scrollTo({ top: 0, behavior: 'smooth' });
    }

    navButtons.forEach(btn => {
      btn.addEventListener('click', (e) => {
        const pageId = btn.getAttribute('data-page');
        if (pageId) activatePage(pageId);
      });
    });

    // simple contact form feedback (prevent default)
    const contactForm = document.getElementById('demo-contact');
    if (contactForm) {
      contactForm.addEventListener('submit', (e) => {
        e.preventDefault();
        alert('✨ Thanks for reaching out! Our team will connect soon. (Demo mode)');
        contactForm.reset();
      });
    }

    // initial active page check in case
    const currentActive = document.querySelector('.nav-link.active');
    if (currentActive) {
      const defaultPage = currentActive.getAttribute('data-page');
      if (defaultPage) activatePage(defaultPage);
    }

    // additional hover animations & image links: external links are set to open safely
    const allExtLinks = document.querySelectorAll('.ext-link');
    allExtLinks.forEach(link => {
      if (link.getAttribute('href') && (link.getAttribute('href').startsWith('http') || link.getAttribute('href').startsWith('https'))) {
        link.setAttribute('target', '_blank');
        link.setAttribute('rel', 'noopener noreferrer');
      }
    });

    // smooth decorative animation for cards entrance (already CSS keyframes)
    console.log('Codewithmuqtada — ready with 8 pages, animations, resources!');