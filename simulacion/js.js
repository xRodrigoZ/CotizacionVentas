function generarResistencias() {
    const Vtotal = 120;
    const I = Math.floor(Math.random() * 50) + 1;
    const Rtotal = Vtotal / I;
    const R1 = Math.floor(Math.random() * Rtotal) + 1;
    const R2 = Rtotal - R1;

    console.log("La corriente generada es:", I);
    console.log("La resistencia R1 es:", R1);
    console.log("La resistencia R2 es:", R2);
    console.log("La resistencia total es:", Rtotal);
}

generarResistencias();
