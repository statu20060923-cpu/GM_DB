function initYouTubePlayer(songId, videoId) {
    const thumb = document.getElementById('thumb-' + songId);
    const container = document.getElementById('youtube-' + songId);

    if (thumb && container) {
        container.addEventListener('click', function() {
            const iframe = document.createElement('iframe');
            iframe.setAttribute('width', '560');
            iframe.setAttribute('height', '315');
            iframe.setAttribute('src', 'https://www.youtube.com/embed/' + videoId + '?autoplay=1');
            iframe.setAttribute('frameborder', '0');
            iframe.setAttribute('allow', 'accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture');
            iframe.setAttribute('allowfullscreen', 'true');

            container.innerHTML = '';
            container.appendChild(iframe);
        });
    }
}
