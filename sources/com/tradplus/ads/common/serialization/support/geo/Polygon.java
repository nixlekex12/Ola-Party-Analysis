package com.tradplus.ads.common.serialization.support.geo;

import com.tradplus.ads.common.serialization.annotation.JSONType;

/* JADX INFO: loaded from: classes4.dex */
@JSONType(orders = {"type", "bbox", "coordinates"}, typeName = "Polygon")
public class Polygon extends Geometry {
    private double[][][] coordinates;

    public Polygon() {
        super("Polygon");
    }

    public double[][][] getCoordinates() {
        return this.coordinates;
    }

    public void setCoordinates(double[][][] r1) {
        this.coordinates = r1;
    }
}
