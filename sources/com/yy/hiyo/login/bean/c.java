package com.yy.hiyo.login.bean;

import com.live.party.R;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.uaasadmin.AccountClaimResult;
import net.ihago.ymicro.srv.uaasadmin.ClaimStatus;
import net.ihago.ymicro.srv.uaasadmin.Script;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ClaimStatus.values().length];
            r0[ClaimStatus.kCSPass.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[ClaimStatus.kCSOk.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[ClaimStatus.kCSFailed.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[ClaimStatus.kCSMobileAlreadyUsed.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[ClaimStatus.kCSDeny.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    private static final String a(long r3) {
        Date r0 = new Date();
        r0.setTime(r3 * ((long) 1000));
        return com.yy.base.utils.d.a.b(r0, "yyyyMMdd HHmmss");
    }

    @NotNull
    public static final List<b> b(@NotNull AccountClaimResult r29, @NotNull String r30, @NotNull String r31) {
        Intrinsics.checkNotNullParameter(r29, "<this>");
        Intrinsics.checkNotNullParameter(r30, "phone");
        Intrinsics.checkNotNullParameter(r31, "vid");
        b[] r4 = new b[2];
        BindStatus r15 = BindStatus.SUCCESS;
        String r8 = x0.k(R.string.login_claim_summited);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.login_claim_summited)");
        Long r5 = r29.submit_timestamp;
        Intrinsics.checkNotNullExpressionValue(r5, "submit_timestamp");
        String r9 = a(r5.longValue());
        String r10 = x0.l(R.string.login_claim_summited_id, new Object[]{r31});
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.login_claim_summited_id, vid)");
        r4[0] = new b("", r15, r8, r9, r10, null, 32, null);
        ClaimStatus r2 = r29.status;
        if (r2 != null) goto L5;
        int r3 = -1;
    L7:
        if (r3 != 1) goto L9;
    L28:
        String r11 = x0.k(R.string.login_claim_success);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.login_claim_success)");
        Long r0 = r29.audit.audit_timestamp;
        Intrinsics.checkNotNullExpressionValue(r0, "audit.audit_timestamp");
        String r12 = a(r0.longValue());
        String r13 = x0.l(R.string.login_claim_success_new_phone, new Object[]{r30});
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.login…success_new_phone, phone)");
        b r1 = new b("", r15, r11, r12, r13, null, 32, null);
    L29:
        r4[1] = r1;
        return r.p(r4);
    L9:
        if (r3 == 2) goto L28;
        if (r3 != 3) goto L13;
    L17:
        BindStatus r17 = BindStatus.REJECTED;
        String r6 = x0.k(R.string.login_claim_rejected);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.login_claim_rejected)");
        Long r7 = r29.audit.audit_timestamp;
        Intrinsics.checkNotNullExpressionValue(r7, "audit.audit_timestamp");
        String r19 = a(r7.longValue());
        Object[] r14 = new Object[1];
        StringBuilder r16 = new StringBuilder();
        String r18 = r29.audit.options.detail_reason;
        if (r18 != null) goto L20;
        r18 = "";
    L20:
        r16.append(r18);
        r16.append('\n');
        List<Script> r20 = r29.audit.options.scripts;
        Intrinsics.checkNotNullExpressionValue(r20, "audit.options.scripts");
        ArrayList r21 = new ArrayList(r.w(r20, 10));
        Iterator<T> r22 = r20.iterator();
        int r23 = 0;
    L22:
        if (r22.hasNext() == false) goto L27;
        Object r110 = r22.next();
        int r111 = r23 + 1;
        if (r23 >= 0) goto L26;
        r.v();
    L26:
        r21.add(r111 + ". " + ((Script) r110).msg);
        r23 = r111;
        goto L22
    L27:
        r16.append(r.r0(r21, "\n", null, null, 0, null, null, 62, null));
        r14[0] = r16.toString();
        String r24 = x0.l(R.string.login_claim_rejected_reason, r14);
        Intrinsics.checkNotNullExpressionValue(r24, "getString(R.string.login…                        )");
        List<String> r25 = r29.audit.options.attachment_urls;
        Intrinsics.checkNotNullExpressionValue(r25, "audit.options.attachment_urls");
        r1 = new b("", r17, r6, r19, r24, r25);
        goto L29
    L13:
        if (r3 == 4) goto L17;
        if (r3 == 5) goto L17;
        BindStatus r26 = BindStatus.PROCESSING;
        String r27 = x0.k(R.string.login_claim_processing);
        Intrinsics.checkNotNullExpressionValue(r27, "getString(R.string.login_claim_processing)");
        String r112 = x0.k(R.string.login_claim_processing_subtitle);
        Intrinsics.checkNotNullExpressionValue(r112, "getString(R.string.login…laim_processing_subtitle)");
        r1 = new b("", r26, r27, r112, "", null, 32, null);
        goto L29
    L5:
        r3 = a.a[r2.ordinal()];
        goto L7
    }
}
