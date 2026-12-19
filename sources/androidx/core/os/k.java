package androidx.core.os;

import android.os.LocaleList;
import androidx.annotation.RequiresApi;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
final class k implements h {
    private final LocaleList a;

    k(Object r1) {
        this.a = (LocaleList) r1;
    }

    @Override // androidx.core.os.h
    public Object a() {
        return this.a;
    }

    public boolean equals(Object r2) {
        return androidx.appcompat.app.e.a(this.a, ((h) r2).a());
    }

    @Override // androidx.core.os.h
    public Locale get(int r2) {
        return androidx.browser.customtabs.g.a(this.a, r2);
    }

    public int hashCode() {
        return i.a(this.a);
    }

    public String toString() {
        return j.a(this.a);
    }
}
