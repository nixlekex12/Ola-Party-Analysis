package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public class TranscodingTimestamp {
    public float alpha;
    public int backgroundColor;
    public int color;
    public String font;
    public String format;
    public int size;
    public int x;
    public int y;

    public TranscodingTimestamp() {
        this.format = "";
        this.font = "";
        this.backgroundColor = -1;
        this.alpha = 1.0f;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("[TranscodingTimestamp: ");
        r0.append(this.x);
        r0.append(", ");
        r0.append(this.y);
        r0.append(", format ");
        r0.append(this.format);
        r0.append(", font ");
        r0.append(this.font);
        r0.append(", size ");
        r0.append(this.size);
        r0.append(", color ");
        r0.append(Integer.toHexString(this.color));
        r0.append(", backgroundColor ");
        int r1 = this.backgroundColor;
        if (r1 != (-1)) goto L5;
        String r2 = "";
    L6:
        r0.append(r2);
        r0.append(", alpha ");
        r0.append(this.alpha);
        r0.append("]");
        return r0.toString();
    L5:
        r2 = Integer.toHexString(r1);
        goto L6
    }
}
