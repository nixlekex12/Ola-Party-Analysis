package kmm.com.hummer.im.model.chat.replyInfo;

import kmm.com.hummer.im._internals.shared.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    public static final C2783a g = null;

    @Nullable
    private MessageReference a;

    @Nullable
    private MessageReference b;

    @Nullable
    private String c;
    private int d;

    @Nullable
    private MessageReference.Type e;
    private boolean f;

    /* JADX INFO: renamed from: kmm.com.hummer.im.model.chat.replyInfo.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2783a {
        private C2783a() {
        }

        public /* synthetic */ C2783a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a() {
            return new a(null, null, "");
        }
    }

    static {
        g = new C2783a(null);
    }

    public a(@Nullable MessageReference r1, @Nullable MessageReference r2, @Nullable String r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public /* synthetic */ a(MessageReference r2, MessageReference r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = null;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = null;
    L11:
        this(r2, r3, r4);
    }

    public final int a() {
        return this.d;
    }

    public final boolean b() {
        return this.f;
    }

    public final boolean c() {
        if (this.e != MessageReference.Type.Root) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public final a d(int r1) {
        this.d = r1;
        return this;
    }

    @NotNull
    public final a e(boolean r1) {
        this.f = r1;
        return this;
    }

    @NotNull
    public final a f(@Nullable MessageReference r1) {
        this.b = r1;
        return this;
    }

    @NotNull
    public final a g(@Nullable MessageReference.Type r1) {
        this.e = r1;
        return this;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("ReplyInfo{");
        k r1 = new k().b("target", this.a).b("root", this.b).b("summary", this.c).b("count", Integer.valueOf(this.d)).b("revoked", Boolean.valueOf(this.f));
        MessageReference.Type r2 = this.e;
        if (r2 == null) goto L5;
        Object r3 = Integer.valueOf(r2.getNumber());
    L6:
        r0.append(r1.b("type", r3));
        r0.append('}');
        return r0.toString();
    L5:
        r3 = MessageReference.Type.Default;
        goto L6
    }
}
