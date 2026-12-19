package com.yy.hiyo.relation.base.symbol;

import com.yy.appbase.data.FriendSymbolInfo;
import com.yy.appbase.service.x;
import java.util.List;
import net.ihago.ymicro.srv.cpadvanced.BatchGetCurrentFriendSignRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface c extends x<FriendSymbolModuleData> {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FriendSymbolInfo a(c r0, long r1, boolean r3, com.yy.appbase.callback.b r4, int r5, Object r6) {
            if (r6 != null) goto L12;
            if ((r5 & 2) == 0) goto L7;
            r3 = false;
        L7:
            if ((r5 & 4) == 0) goto L10;
            r4 = null;
        L10:
            return r0.z4(r1, r3, r4);
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqSymbol");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(c r0, List r1, com.yy.appbase.callback.b r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.Xx(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqSymbols");
        }
    }

    @NotNull
    FriendSymbolInfo I6(long r1);

    void Ll();

    void Xx(@NotNull List<Long> r1, @Nullable com.yy.appbase.callback.b<BatchGetCurrentFriendSignRes> r2);

    void rO(long r1);

    @NotNull
    FriendSymbolInfo z4(long r1, boolean r3, @Nullable com.yy.appbase.callback.b<FriendSymbolInfo> r4);
}
