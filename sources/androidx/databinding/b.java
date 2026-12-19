package androidx.databinding;

/* JADX INFO: loaded from: classes.dex */
abstract class b extends androidx.databinding.a {

    class a extends j.a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // androidx.databinding.j.a
        public void a(j r1, int r2) {
            this.a.notifyChange();
        }
    }

    public b() {
    }

    public b(j... r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.length == 0) goto L12;
        a r0 = new a(this);
        int r1 = 0;
    L8:
        if (r1 >= r4.length) goto L13;
        r4[r1].addOnPropertyChangedCallback(r0);
        r1 = r1 + 1;
        goto L8
    L13:
        return;
    }
}
