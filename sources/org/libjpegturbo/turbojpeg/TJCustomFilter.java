package org.libjpegturbo.turbojpeg;

import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes12.dex */
public interface TJCustomFilter {
    void customFilter(ShortBuffer r1, Rectangle r2, Rectangle r3, int r4, int r5, TJTransform r6) throws TJException;
}
