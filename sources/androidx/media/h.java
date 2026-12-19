package androidx.media;

import android.media.session.MediaSessionManager$RemoteUserInfo;

/* JADX INFO: loaded from: classes.dex */
final class h implements f {
    final MediaSessionManager$RemoteUserInfo a;

    h(String r2, int r3, int r4) {
        this.a = new MediaSessionManager$RemoteUserInfo(r2, r3, r4);
    }

    public boolean equals(Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof h) == true) goto L10;
        return false;
    L10:
        return g.a(this.a, ((h) r2).a);
    }

    public int hashCode() {
        return androidx.core.util.c.b(new Object[]{this.a});
    }
}
