package com.tradplus.ads.common.serialization.support.geo;

import com.tradplus.ads.common.serialization.annotation.JSONField;
import com.tradplus.ads.common.serialization.annotation.JSONType;

/* JADX INFO: loaded from: classes4.dex */
@JSONType(orders = {"type", "bbox", "coordinates"}, typeName = "Point")
public class Point extends Geometry {
    private double latitude;
    private double longitude;

    public Point() {
        super("Point");
    }

    public double[] getCoordinates() {
        return new double[]{this.longitude, this.latitude};
    }

    @JSONField(serialize = false)
    public double getLatitude() {
        return this.latitude;
    }

    @JSONField(serialize = false)
    public double getLongitude() {
        return this.longitude;
    }

    public void setCoordinates(double[] r4) {
        if (r4 != null) goto L4;
    L12:
        this.longitude = 0.0d;
        this.latitude = 0.0d;
        return;
    L4:
        if (r4.length == 0) goto L12;
        if (r4.length != 1) goto L10;
        this.longitude = r4[0];
        return;
    L10:
        this.longitude = r4[0];
        this.latitude = r4[1];
    }

    @JSONField(deserialize = false)
    public void setLatitude(double r1) {
        this.latitude = r1;
    }

    @JSONField(deserialize = false)
    public void setLongitude(double r1) {
        this.longitude = r1;
    }
}
