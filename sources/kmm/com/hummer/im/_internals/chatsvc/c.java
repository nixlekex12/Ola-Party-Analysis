package kmm.com.hummer.im._internals.chatsvc;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import kmm.com.hummer.im._internals.bridge.h;
import kmm.com.hummer.im._internals.proto.ImProto;
import kmm.com.hummer.im._internals.proto.ReplyProto;
import kmm.com.hummer.im._internals.proto.f0;
import kmm.com.hummer.im._internals.proto.g0;
import kmm.com.hummer.im._internals.proto.i;
import kmm.com.hummer.im._internals.proto.j;
import kmm.com.hummer.im._internals.proto.k;
import kmm.com.hummer.im._internals.proto.n;
import kmm.com.hummer.im._internals.proto.o;
import kmm.com.hummer.im._internals.proto.p;
import kmm.com.hummer.im._internals.proto.r;
import kmm.com.hummer.im._internals.proto.s;
import kmm.com.hummer.im._internals.proto.t;
import kmm.com.hummer.im._internals.proto.v;
import kmm.com.hummer.im._internals.proto.w;
import kmm.com.hummer.im.model.chat.RevokeType;
import kmm.com.hummer.im.model.chat.replyInfo.MessageReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {

    @NotNull
    public static final c a = null;

    @Metadata
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ImProto.RevokeType.values().length];
            r0[ImProto.RevokeType.kUserRevoke.ordinal()] = 1;
            r0[ImProto.RevokeType.kReportRevoke.ordinal()] = 2;
            a = r0;
        }
    }

    static {
        a = new c();
    }

    private c() {
    }

    private final String a(String r2) {
        if (Intrinsics.c("", r2) == false) goto L6;
        return null;
    L6:
        return r2;
    }

    private final kmm.com.hummer.im.model.chat.c b(byte[] r8, long r9) throws Throwable {
        i r10 = i.Companion.a().b(r8).a();
        kmm.com.hummer.im.model.chat.b r0 = kmm.com.hummer.im.model.chat.b.a.c(r10.f(), r10.a());
        if (r0 != null) goto L6;
        h.b("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseBatchAppSessionMessage").e("Unrecognized content").c("msgType", Integer.valueOf(r10.f())).c(RemoteMessageConst.Notification.CONTENT, r10.a()));
        return null;
    L6:
        kmm.com.hummer.im.model.chat.c r4 = new kmm.com.hummer.im.model.chat.c(null, null, 3, null);
        r4.u(r0);
        kmm.com.hummer.im.model.id.d r1 = b.a(r10.e(), r10.d());
        kmm.com.hummer.im.model.id.d r3 = b.a(r10.i(), r10.h());
        if (r1 == null) goto L9;
        if (r3 == null) goto L9;
    L10:
        r4.E(r1);
        r4.A(r3);
        r4.y(q(r10.g()));
        r4.M(r10.j());
        r4.L(r9);
        r4.F(r9);
        r4.I(new kmm.com.hummer.im.model.chat.states.a());
        r4.s(a(r10.b()));
        r4.w(r10.c());
        return r4;
    L9:
        h.e("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseBatchAppSessionMessage").e("Unrecognized sender/receiver").c("sender", r10.e()).c("receiver", r10.i()));
        goto L10
    }

    private final kmm.com.hummer.im.model.chat.c c(byte[] r5, long r6) throws Throwable {
        f0 r7 = f0.Companion.a().b(r5).a();
        kmm.com.hummer.im.model.chat.c r0 = new kmm.com.hummer.im.model.chat.c(null, null, 3, null);
        r0.u(new kmm.com.hummer.im.model.chat.contents.a(r7.a()));
        r0.E(new kmm.com.hummer.im.model.id.e(r7.b()));
        r0.A(kmm.com.hummer.im.d.a.u());
        r0.y(q(r7.c()));
        r0.M(r7.d());
        r0.L(r6);
        r0.F(r6);
        r0.I(new kmm.com.hummer.im.model.chat.states.a());
        return r0;
    }

    private final kmm.com.hummer.im.model.chat.c d(byte[] r6, long r7) throws Throwable {
        j r8 = j.Companion.a().b(r6).a();
        kmm.com.hummer.im.model.chat.b r0 = kmm.com.hummer.im.model.chat.b.a.c(r8.e(), r8.a());
        if (r0 != null) goto L6;
        h.b("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseBatchP2PMessage").e("Unrecognized content").c("msgType", Integer.valueOf(r8.e())).c(RemoteMessageConst.Notification.CONTENT, r8.a()));
        return null;
    L6:
        kmm.com.hummer.im.model.chat.c r2 = new kmm.com.hummer.im.model.chat.c(null, null, 3, null);
        r2.u(r0);
        r2.E(new kmm.com.hummer.im.model.id.e(r8.d()));
        r2.A(kmm.com.hummer.im.d.a.u());
        r2.y(q(r8.f()));
        r2.M(r8.g());
        r2.L(r7);
        r2.F(r7);
        r2.I(new kmm.com.hummer.im.model.chat.states.a());
        r2.s(a(r8.b()));
        r2.w(r8.c());
        return r2;
    }

    private final kmm.com.hummer.im.model.chat.c e(byte[] r17, long r18) throws Throwable {
        k r2 = k.Companion.a().b(r17).a();
        kmm.com.hummer.im.model.chat.b r3 = kmm.com.hummer.im.model.chat.b.a.c(r2.f(), r2.a());
        if (r3 != null) goto L6;
        h.b("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseBroadCastAppSessionMessage").e("Unrecognized content").c("msgType", Integer.valueOf(r2.f())).c(RemoteMessageConst.Notification.CONTENT, r2.a()));
        return null;
    L6:
        kmm.com.hummer.im.model.chat.c r7 = new kmm.com.hummer.im.model.chat.c(null, null, 3, null);
        r7.u(r3);
        kmm.com.hummer.im.model.id.d r4 = b.a(r2.e(), r2.d());
        kmm.com.hummer.im._internals.log.trace.a.C2753a r8 = kmm.com.hummer.im._internals.log.trace.a.f;
        h.d("MSGPS", r8.a("parseBroadCastAppSessionMessage").e("sender").c("sender type", r2.e()).c("id", Long.valueOf(r2.d())));
        kmm.com.hummer.im.model.id.d r9 = b.a(r2.h(), r2.g());
        h.d("MSGPS", r8.a("parseBroadCastAppSessionMessage").e("receiver").c("receiver type", r2.h()).c("id", Long.valueOf(r2.g())));
        if (r4 == null) goto L9;
        if (r9 == null) goto L9;
    L10:
        r7.E(r4);
        r7.A(r9);
        r7.y(null);
        r7.M(r2.i());
        r7.L(r18);
        r7.F(r18);
        r7.I(new kmm.com.hummer.im.model.chat.states.a());
        r7.s(a(r2.b()));
        r7.w(r2.c());
        return r7;
    L9:
        h.e("MSGPS", r8.a("parseBroadCastAppSessionMessage").e("Unrecognized sender/receiver").c("sender", r2.e()).c("receiver", r2.h()));
        goto L10
    }

    private final kmm.com.hummer.im.model.chat.c h(byte[] r2, long r3, ImProto.Action r5) {
    L58:
        th = move-exception;
        h.b("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parse").c("action", r5).c(RemoteMessageConst.MessageBody.MSG, r2).c("exception", th.getMessage()));
        return null;
    L3:
        if (r5 != ImProto.Action.kP2PChat) goto L7;
        return p(r2, r3);
    L7:
        if (r5 != ImProto.Action.kFanoutAppSessionChat) goto L11;
        return i(r2, r3);
    L11:
        if (r5 != ImProto.Action.kRevokeAppSessionChat) goto L15;
        return t(r2, r3);
    L15:
        if (r5 != ImProto.Action.kRevokeP2PChat) goto L19;
        return r(r2, r3);
    L19:
        if (r5 != ImProto.Action.kMultiCastAppSessionChat) goto L23;
        return n(r2, r3);
    L23:
        if (r5 != ImProto.Action.kChatMessageModified) goto L27;
        return l(r2, r3);
    L27:
        if (r5 != ImProto.Action.kBatchP2PChat) goto L31;
        return d(r2, r3);
    L31:
        if (r5 != ImProto.Action.kMultiCastP2PChat) goto L35;
        return o(r2, r3);
    L35:
        if (r5 != ImProto.Action.kModifyAppSessionChat) goto L39;
        return m(r2, r3);
    L39:
        if (r5 != ImProto.Action.kBatchAppSessionChat) goto L43;
        return b(r2, r3);
    L43:
        if (r5 != ImProto.Action.kBroadCastAppSessionChat) goto L47;
        return e(r2, r3);
    L47:
        if (r5 != ImProto.Action.kBatchNotify) goto L51;
        return c(r2, r3);
    L51:
        if (r5 != ImProto.Action.kGroupNotify) goto L55;
        return j(r2, r3);
    L55:
        if (r5 == ImProto.Action.kInsertChatHistory) goto L57;
        return null;
    L57:
        return k(r2, r3);
    }

    private final kmm.com.hummer.im.model.chat.c i(byte[] r8, long r9) throws Throwable {
        n r10 = n.Companion.a().b(r8).a();
        kmm.com.hummer.im.model.chat.b r0 = kmm.com.hummer.im.model.chat.b.a.c(r10.f(), r10.a());
        if (r0 != null) goto L6;
        h.b("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseFanoutMessage").e("Unrecognized content").c("msgType", Integer.valueOf(r10.f())).c(RemoteMessageConst.Notification.CONTENT, r10.a()));
        return null;
    L6:
        kmm.com.hummer.im.model.chat.c r4 = new kmm.com.hummer.im.model.chat.c(null, null, 3, null);
        r4.u(r0);
        kmm.com.hummer.im.model.id.d r1 = b.a(r10.e(), r10.d());
        kmm.com.hummer.im.model.id.d r3 = b.a(r10.i(), r10.h());
        if (r1 == null) goto L9;
        if (r3 == null) goto L9;
    L10:
        r4.E(r1);
        r4.A(r3);
        r4.y(q(r10.g()));
        r4.M(r10.j());
        r4.L(r9);
        r4.F(r9);
        r4.I(new kmm.com.hummer.im.model.chat.states.a());
        r4.s(a(r10.b()));
        r4.w(r10.c());
        return r4;
    L9:
        h.e("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseFanoutMessage").e("Unrecognized sender/receiver").c("sender", r10.e()).c("receiver", r10.i()));
        goto L10
    }

    private final kmm.com.hummer.im.model.chat.c j(byte[] r6, long r7) throws Throwable {
        g0 r8 = g0.Companion.a().b(r6).a();
        kmm.com.hummer.im.model.chat.c r0 = new kmm.com.hummer.im.model.chat.c(null, null, 3, null);
        r0.u(new kmm.com.hummer.im.model.chat.contents.a(r8.a()));
        r0.E(new kmm.com.hummer.im.model.id.e(r8.b()));
        r0.A(new kmm.com.hummer.im.model.id.b(r8.c()));
        r0.y(null);
        r0.M(r8.d());
        r0.L(r7);
        r0.F(r7);
        r0.I(new kmm.com.hummer.im.model.chat.states.a());
        return r0;
    }

    private final kmm.com.hummer.im.model.chat.c k(byte[] r9, long r10) throws Throwable {
        o r11 = o.Companion.a().b(r9).a();
        kmm.com.hummer.im.model.chat.b r0 = kmm.com.hummer.im.model.chat.b.a.c(r11.d(), r11.a());
        if (r0 != null) goto L6;
        h.b("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseInsertChatHistory").e("Unrecognized content").c("msgType", Integer.valueOf(r11.d())).c(RemoteMessageConst.Notification.CONTENT, r11.a()));
        return null;
    L6:
        kmm.com.hummer.im.model.chat.c r4 = new kmm.com.hummer.im.model.chat.c(null, null, 3, null);
        r4.u(r0);
        kmm.com.hummer.im.model.id.d r1 = b.a(r11.c(), r11.b());
        kmm.com.hummer.im.model.id.d r5 = b.a(r11.f(), r11.e());
        if (r1 == null) goto L9;
        if (r5 == null) goto L9;
    L10:
        r4.E(r1);
        r4.A(r5);
        r4.y(null);
        r4.M(r11.g());
        r4.L(r10);
        r4.F(r10);
        r4.I(new kmm.com.hummer.im.model.chat.states.a());
        return r4;
    L9:
        h.e("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseInsertChatHistory").e("Unrecognized sender/receiver").c("sender", r11.c()).c("receiver", r11.f()));
        goto L10
    }

    private final kmm.com.hummer.im.model.chat.c l(byte[] r9, long r10) throws Throwable {
        ImProto.a r11 = ImProto.a.Companion.a().b(r9).a();
        kmm.com.hummer.im.model.chat.b r0 = kmm.com.hummer.im.model.chat.b.a.c(r11.d(), r11.a());
        if (r0 != null) goto L6;
        h.b("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseMessageModified").e("Unrecognized content").c("msgType", Integer.valueOf(r11.d())).c(RemoteMessageConst.Notification.CONTENT, r11.a()));
        return null;
    L6:
        kmm.com.hummer.im.model.chat.c r4 = new kmm.com.hummer.im.model.chat.c(null, null, 3, null);
        r4.u(r0);
        kmm.com.hummer.im.model.id.d r1 = b.a(r11.c(), r11.b());
        kmm.com.hummer.im.model.id.d r5 = b.a(r11.f(), r11.e());
        if (r1 == null) goto L9;
        if (r5 == null) goto L9;
    L10:
        r4.E(r1);
        r4.A(r5);
        r4.y(null);
        r4.M(r11.g());
        r4.L(r10);
        r4.F(r10);
        r4.I(new kmm.com.hummer.im.model.chat.states.a());
        return r4;
    L9:
        h.e("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseMessageModified").e("Unrecognized sender/receiver").c("sender", r11.c()).c("receiver", r11.f()));
        goto L10
    }

    private final kmm.com.hummer.im.model.chat.c m(byte[] r9, long r10) throws Throwable {
        p r11 = p.Companion.a().b(r9).a();
        kmm.com.hummer.im.model.chat.b r0 = kmm.com.hummer.im.model.chat.b.a.c(r11.f(), r11.a());
        if (r0 != null) goto L6;
        h.b("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseModifyAppSessionChat").e("Unrecognized content").c("msgType", Integer.valueOf(r11.f())).c(RemoteMessageConst.Notification.CONTENT, r11.a()));
        return null;
    L6:
        kmm.com.hummer.im.model.chat.c r4 = new kmm.com.hummer.im.model.chat.c(null, null, 3, null);
        r4.u(r0);
        kmm.com.hummer.im.model.id.d r1 = b.a(r11.e(), r11.d());
        kmm.com.hummer.im.model.id.d r5 = b.a(r11.h(), r11.g());
        if (r1 == null) goto L9;
        if (r5 == null) goto L9;
    L10:
        r4.E(r1);
        r4.A(r5);
        r4.y(null);
        r4.M(r11.i());
        r4.L(r10);
        r4.F(r10);
        r4.I(new kmm.com.hummer.im.model.chat.states.a());
        r4.s(a(r11.b()));
        r4.w(r11.c());
        return null;
    L9:
        h.e("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseModifyAppSessionChat").e("Unrecognized sender/receiver").c("sender", r11.e()).c("receiver", r11.h()));
        goto L10
    }

    private final kmm.com.hummer.im.model.chat.c n(byte[] r8, long r9) throws Throwable {
        r r10 = r.Companion.a().b(r8).a();
        kmm.com.hummer.im.model.chat.b r0 = kmm.com.hummer.im.model.chat.b.a.c(r10.f(), r10.a());
        if (r0 != null) goto L6;
        h.b("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseMultiCastMessage").e("Unrecognized content").c("msgType", Integer.valueOf(r10.f())).c(RemoteMessageConst.Notification.CONTENT, r10.a()));
        return null;
    L6:
        kmm.com.hummer.im.model.id.d r3 = b.a(r10.e(), r10.d());
        kmm.com.hummer.im.model.id.d r4 = b.a(r10.j(), r10.i());
        if (r3 == null) goto L14;
        if (r4 == null) goto L14;
        kmm.com.hummer.im.model.chat.c r1 = new kmm.com.hummer.im.model.chat.c(null, null, 3, null);
        r1.u(r0);
        r1.E(r3);
        r1.A(r4);
        r1.L(r9);
        r1.F(r9);
        r1.y(q(r10.g()));
        r1.M(r10.k());
        r1.I(new kmm.com.hummer.im.model.chat.states.a());
        r1.s(a(r10.b()));
        r1.w(r10.c());
        ReplyProto.c r11 = r10.h();
        if (r11 == null) goto L13;
        r1.B(v(r11));
    L13:
        return r1;
    L14:
        h.e("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseMultiCasMessage").e("Unrecognized sender/receiver").c("sender", r10.e()).c("receiver", r10.j()));
        return null;
    }

    private final kmm.com.hummer.im.model.chat.c o(byte[] r6, long r7) throws Throwable {
        s r8 = s.Companion.a().b(r6).a();
        kmm.com.hummer.im.model.chat.b r0 = kmm.com.hummer.im.model.chat.b.a.c(r8.e(), r8.a());
        if (r0 != null) goto L6;
        h.b("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseMultiCastP2PMessage").e("Unrecognized content").c("msgType", Integer.valueOf(r8.e())).c(RemoteMessageConst.Notification.CONTENT, r8.a()));
        return null;
    L6:
        kmm.com.hummer.im.model.chat.c r2 = new kmm.com.hummer.im.model.chat.c(null, null, 3, null);
        r2.u(r0);
        r2.E(new kmm.com.hummer.im.model.id.e(r8.d()));
        r2.A(kmm.com.hummer.im.d.a.u());
        r2.y(q(r8.f()));
        r2.M(r8.g());
        r2.L(r7);
        r2.F(r7);
        r2.I(new kmm.com.hummer.im.model.chat.states.a());
        r2.s(a(r8.b()));
        r2.w(r8.c());
        return r2;
    }

    private final kmm.com.hummer.im.model.chat.c p(byte[] r6, long r7) throws Throwable {
        t r8 = t.Companion.a().b(r6).a();
        kmm.com.hummer.im.model.chat.b r0 = kmm.com.hummer.im.model.chat.b.a.c(r8.e(), r8.a());
        if (r0 != null) goto L6;
        h.b("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseP2PMessage").e("Unrecognized content").c("msgType", Integer.valueOf(r8.e())).c(RemoteMessageConst.Notification.CONTENT, r8.a()));
        return null;
    L6:
        kmm.com.hummer.im.model.chat.c r2 = new kmm.com.hummer.im.model.chat.c(null, null, 3, null);
        kmm.com.hummer.im.model.id.e r1 = new kmm.com.hummer.im.model.id.e(r8.h());
        r2.u(r0);
        r2.E(new kmm.com.hummer.im.model.id.e(r8.d()));
        r2.A(r1);
        r2.y(q(r8.f()));
        r2.M(r8.i());
        r2.L(r7);
        r2.F(r7);
        r2.I(new kmm.com.hummer.im.model.chat.states.a());
        r2.s(a(r8.b()));
        r2.w(r8.c());
        r2.K(r8.g());
        return r2;
    }

    private final kmm.com.hummer.im.model.chat.d q(ImProto.d r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        return new kmm.com.hummer.im.model.chat.d(r5.d(), r5.a(), r5.c(), r5.b());
    }

    private final kmm.com.hummer.im.model.chat.c r(byte[] r5, long r6) throws Throwable {
        w r7 = w.Companion.a().b(r5).a();
        kmm.com.hummer.im.model.chat.c r0 = new kmm.com.hummer.im.model.chat.c(null, null, 3, null);
        r0.E(new kmm.com.hummer.im.model.id.e(r7.c()));
        r0.A(new kmm.com.hummer.im.model.id.e(r7.f()));
        r0.L(r6);
        r0.F(r6);
        r0.M(r7.g());
        r0.s(a(r7.a()));
        r0.w(r7.b());
        r0.K(r7.e());
        r0.I(new kmm.com.hummer.im.model.chat.states.f());
        if (r7.d() != ImProto.a.e(ImProto.RevokeOption.kRemoveMessage)) goto L5;
        r0.I(new kmm.com.hummer.im.model.chat.states.a());
    L5:
        return r0;
    }

    private final RevokeType s(ImProto.RevokeType r2) {
        if (r2 != null) goto L4;
        int r3 = -1;
    L6:
        if (r3 == 1) goto L12;
        if (r3 == 2) goto L14;
        return RevokeType.Unrecognized;
    L14:
        return RevokeType.ReportRevoke;
    L12:
        return RevokeType.UserRevoke;
    L4:
        r3 = a.a[r2.ordinal()];
        goto L6
    }

    private final kmm.com.hummer.im.model.chat.c t(byte[] r4, long r5) throws Throwable {
        v r6 = v.Companion.a().b(r4).a();
        kmm.com.hummer.im.model.id.d r7 = b.a(r6.c(), r6.b());
        kmm.com.hummer.im.model.id.d r8 = b.a(r6.g(), r6.f());
        if (r8 != null) goto L6;
        h.e("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseRevokedMessage").e("Unrecognized receiver").c("receiver", r6.g()));
        return null;
    L6:
        kmm.com.hummer.im.model.chat.c r1 = new kmm.com.hummer.im.model.chat.c(null, null, 3, null);
        r1.s(r6.a());
        r1.E(r7);
        r1.A(r8);
        r1.L(r6.e());
        r1.F(r6.e());
        r1.M(r6.h());
        r1.I(new kmm.com.hummer.im.model.chat.states.f());
        if (r6.d() != ImProto.a.e(ImProto.RevokeOption.kRemoveMessage)) goto L9;
        r1.I(new kmm.com.hummer.im.model.chat.states.a());
    L9:
        return r1;
    }

    private final MessageReference u(ReplyProto.e r5, MessageReference.Type r6) {
        return new MessageReference(r5.b(), r5.a(), r6);
    }

    private final kmm.com.hummer.im.model.chat.replyInfo.a v(ReplyProto.c r5) {
        ReplyProto.e r0 = r5.b();
        MessageReference r1 = null;
        if (r0 == null) goto L5;
        MessageReference r2 = u(r0, MessageReference.Type.Children);
    L6:
        ReplyProto.e r3 = r5.c();
        if (r3 == null) goto L9;
        r1 = u(r3, MessageReference.Type.Root);
    L9:
        String r6 = Arrays.toString(r5.a());
        Intrinsics.checkNotNullExpressionValue(r6, "toString(this)");
        return new kmm.com.hummer.im.model.chat.replyInfo.a(r2, r1, r6);
    L5:
        r2 = null;
        goto L6
    }

    @Nullable
    public final kmm.com.hummer.im.model.chat.c f(@NotNull byte[] r2, long r3, @NotNull ImProto.Action r5, boolean r6, @Nullable ImProto.RevokeType r7, boolean r8, @NotNull ImProto.Attribute r9) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r5, "action");
        Intrinsics.checkNotNullParameter(r9, "attribute");
        kmm.com.hummer.im.model.chat.c r4 = h(r2, r3, r5);
        if (r4 == null) goto L6;
        if (r6 == false) goto L6;
        r4.I(new kmm.com.hummer.im.model.chat.states.f());
    L6:
        if (r4 != null) goto L8;
    L10:
        if (r4 == null) goto L13;
        r4.x(r8);
    L13:
        if (r4 == null) goto L16;
        r4.t(r9);
    L16:
        return r4;
    L8:
        if ((r4.k() instanceof kmm.com.hummer.im.model.chat.states.f) == false) goto L10;
        r4.C(s(r7));
        goto L10
    }

    @Nullable
    public final kmm.com.hummer.im.model.chat.c g(@NotNull byte[] r17, long r18, @NotNull ImProto.Action r20, boolean r21, boolean r22, int r23, @NotNull ReplyProto.ReplyType r24, @NotNull ImProto.RevokeType r25, boolean r26, @Nullable ImProto.Attribute r27) {
        Intrinsics.checkNotNullParameter(r17, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r20, "action");
        Intrinsics.checkNotNullParameter(r24, "type");
        Intrinsics.checkNotNullParameter(r25, "revokeType");
        if (r27 != null) goto L5;
        ImProto.Attribute r9 = ImProto.Attribute.kAccept;
    L6:
        kmm.com.hummer.im.model.chat.c r1 = f(r17, r18, r20, r21, r25, r26, r9);
        if (r1 != null) goto L38;
    L37:
        return r1;
    L38:
    L35:
        th = move-exception;
        h.b("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseContentByReplyInfo").c("action", r20).c(RemoteMessageConst.MessageBody.MSG, r1).c("exception", th.getMessage()));
        goto L37
    L9:
        if (r1.q() == false) goto L16;
        kmm.com.hummer.im.model.chat.replyInfo.a r2 = r1.f();     // Catch: Throwable -> L35
        if (r2 == null) goto L13;
        r2.d(r23);     // Catch: Throwable -> L35
    L13:
        kmm.com.hummer.im.model.chat.replyInfo.a r0 = r1.f();     // Catch: Throwable -> L35
        if (r0 == null) goto L17;
        r0.g(MessageReference.Type.Companion.a(ReplyProto.a.b(r24)));     // Catch: Throwable -> L35
    L17:
        kmm.com.hummer.im.model.chat.replyInfo.a r3 = r1.f();     // Catch: Throwable -> L35
        if (r3 == null) goto L20;
        r3.e(r22);     // Catch: Throwable -> L35
    L20:
        kmm.com.hummer.im.model.chat.replyInfo.a r4 = r1.f();     // Catch: Throwable -> L35
        boolean r5 = true;
        if (r4 != null) goto L23;
    L25:
        r5 = false;
    L26:
        if (r5 == false) goto L33;
        kmm.com.hummer.im.model.chat.replyInfo.a r6 = r1.f();     // Catch: Throwable -> L35
        if (r6 == null) goto L33;
        String r7 = r1.p();     // Catch: Throwable -> L35
        if (r7 != null) goto L32;
        r7 = "";
    L32:
        r6.f(new MessageReference(r7, r1.o(), MessageReference.Type.Root));     // Catch: Throwable -> L35
    L33:
        h.a("MSGPS", kmm.com.hummer.im._internals.log.trace.a.f.a("parseContentByReplyInfo").e("rMsg").c(RemoteMessageConst.MessageBody.MSG, r1.toString()).c("r", r1.f().toString()));     // Catch: Throwable -> L35
        goto L37
    L23:
        if (r4.c() != true) goto L25;
    L16:
        r1.B(new kmm.com.hummer.im.model.chat.replyInfo.a(null, null, null, 7, null).d(r23).g(MessageReference.Type.Companion.a(ReplyProto.a.b(r24))));     // Catch: Throwable -> L35
        goto L17
    L5:
        r9 = r27;
        goto L6
    }
}
