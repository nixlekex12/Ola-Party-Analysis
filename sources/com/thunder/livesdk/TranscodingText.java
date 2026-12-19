package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public class TranscodingText {
    public float alpha;
    public int backgroundColor;
    public int color;
    public String content;
    public String font;
    public int size;
    public int x;
    public int y;

    public TranscodingText() {
        this.content = "";
        this.font = "";
        this.backgroundColor = -1;
        this.alpha = 1.0f;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("[TranscodingText: x");
        r0.append(this.x);
        r0.append(", y ");
        r0.append(this.y);
        r0.append(", content ");
        r0.append(this.content);
        r0.append(", font ");
        r0.append(this.font);
        r0.append(", ");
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
