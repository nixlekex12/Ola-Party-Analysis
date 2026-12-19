package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class w0 implements f1 {
    private final boolean a;

    public w0(boolean r1) {
        this.a = r1;
    }

    @Override // kotlinx.coroutines.f1
    public boolean a() {
        return this.a;
    }

    @Override // kotlinx.coroutines.f1
    @Nullable
    public w1 getList() {
        return null;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("Empty{");
        if (a() == false) goto L5;
        String r1 = "Active";
    L6:
        r0.append(r1);
        r0.append('}');
        return r0.toString();
    L5:
        r1 = "New";
        goto L6
    }
}
