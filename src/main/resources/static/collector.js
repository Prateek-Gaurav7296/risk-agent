async function collectSignals(){

    const canvas = document.createElement("canvas");
    const gl = canvas.getContext("webgl");

    let renderer = "";
    let vendor = "";

    if(gl){
        const debugInfo = gl.getExtension("WEBGL_debug_renderer_info");
        if(debugInfo){
            renderer = gl.getParameter(debugInfo.UNMASKED_RENDERER_WEBGL);
            vendor = gl.getParameter(debugInfo.UNMASKED_VENDOR_WEBGL);
        }
    }

    return {
        userAgent: navigator.userAgent,
        language: navigator.language,
        platform: navigator.platform,
        timezone: Intl.DateTimeFormat().resolvedOptions().timeZone,
        screenResolution: screen.width + "x" + screen.height,
        referrer: document.referrer,
        currentDomain: window.location.hostname,
        iframe: window !== window.top,
        timestamp: Date.now(),

        webdriver: navigator.webdriver,
        pluginsCount: navigator.plugins.length,
        mimeTypesCount: navigator.mimeTypes.length,
        hardwareConcurrency: navigator.hardwareConcurrency,
        deviceMemory: navigator.deviceMemory,

        webglVendor: vendor,
        webglRenderer: renderer
    };
}

async function sendSignals(){

    const signals = await collectSignals();

    fetch("/api/security/malware-detection",{
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        credentials: "include",
        body: JSON.stringify(signals)
    }).then(res => res.json())
      .then(data => console.log("Risk Result:", data))
      .catch(err => console.error("Error sending signals:", err));

}

// Optional: invoke for testing
// sendSignals();
