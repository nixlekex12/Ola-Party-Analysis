package androidx.privacysandbox.ads.adservices.appsetid;

import android.adservices.appsetid.AppSetId;
import android.annotation.SuppressLint;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresExtension;
import androidx.core.os.l;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class AppSetIdManager {

    @NotNull
    public static final a a = null;

    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    @RequiresExtension
    @SourceDebugExtension
    private static final class Api33Ext4Impl extends AppSetIdManager {

        @NotNull
        private final android.adservices.appsetid.AppSetIdManager b;

        public static final /* synthetic */ android.adservices.appsetid.AppSetIdManager b(Api33Ext4Impl r0) {
            return r0.b;
        }

        private final androidx.privacysandbox.ads.adservices.appsetid.a c(AppSetId r4) {
            if (r4.getScope() != 1) goto L6;
            String r5 = r4.getId();
            Intrinsics.checkNotNullExpressionValue(r5, "response.id");
            return new androidx.privacysandbox.ads.adservices.appsetid.a(r5, 1);
        L6:
            String r6 = r4.getId();
            Intrinsics.checkNotNullExpressionValue(r6, "response.id");
            return new androidx.privacysandbox.ads.adservices.appsetid.a(r6, 2);
        }

        private final Object d(c<? super AppSetId> r5) {
            m r0 = new m(kotlin.coroutines.intrinsics.a.c(r5), 1);
            r0.B();
            b(this).getAppSetId(new androidx.privacysandbox.ads.adservices.adid.c(), l.a(r0));
            Object r1 = r0.v();
            if (r1 != kotlin.coroutines.intrinsics.a.d()) goto L5;
            e.c(r5);
        L5:
            return r1;
        }

        @Override // androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManager
        @DoNotInline
        @Nullable
        public Object a(@NotNull c<? super androidx.privacysandbox.ads.adservices.appsetid.a> r5) {
            if ((r5 instanceof AppSetIdManager$Api33Ext4Impl$getAppSetId$1) == false) goto L7;
            AppSetIdManager$Api33Ext4Impl$getAppSetId$1 r0 = (AppSetIdManager$Api33Ext4Impl$getAppSetId$1) r5;
            int r1 = r0.label;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.label = r1 - Integer.MIN_VALUE;
        L8:
            Object r6 = r0.result;
            Object r2 = kotlin.coroutines.intrinsics.a.d();
            int r3 = r0.label;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            Api33Ext4Impl r4 = (Api33Ext4Impl) r0.L$0;
            n.b(r6);
        L19:
            return r4.c((AppSetId) r6);
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            n.b(r6);
            r0.L$0 = this;
            r0.label = 1;
            r6 = d(r0);
            if (r6 != r2) goto L17;
            return r2;
        L17:
            r4 = this;
        L7:
            r0 = new AppSetIdManager$Api33Ext4Impl$getAppSetId$1(this, r5);
            goto L8
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    @Nullable
    public abstract Object a(@NotNull c<? super androidx.privacysandbox.ads.adservices.appsetid.a> r1);
}
