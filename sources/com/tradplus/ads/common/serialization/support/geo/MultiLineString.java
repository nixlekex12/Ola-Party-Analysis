package com.tradplus.ads.common.serialization.support.geo;

import com.tradplus.ads.common.serialization.annotation.JSONType;

/* JADX INFO: loaded from: classes4.dex */
@JSONType(orders = {"type", "bbox", "coordinates"}, typeName = "MultiLineString")
public class MultiLineString extends Geometry {
    private double[][][] coordinates;

    public MultiLineString() {
        super("MultiLineString");
    }

    public double[][][] getCoordinates() {
        return this.coordinates;
    }

    public void setCoordinates(double[][][] r1) {
        this.coordinates = r1;
    }
}
