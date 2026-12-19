package com.yy.hiyo.newchannellist.v5.listui.holder;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.proto.RoomBannerStyleType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.EventTracking;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class BannerExtData {

    @NotNull
    public static final a Companion = null;

    @SerializedName("ch")
    @Nullable
    private final RoomTabItem.Builder ch;

    @SerializedName("gt")
    @Nullable
    private final BannerExtDataToGeterOrGifToMe gt;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final void b(String r7, BannerExtData r8) {
            JSONObject r1 = new JSONObject(r7);     // Catch: Exception -> L28
            Integer r2 = 0;     // Catch: Exception -> L28
            if (r8.getGt() == null) goto L13;
            JSONObject r3 = r1.optJSONObject("gt");     // Catch: Exception -> L28
            if (r3 == null) goto L11;
            JSONObject r4 = r3.optJSONObject("ch");     // Catch: Exception -> L28
            if (r4 == null) goto L11;
            r2 = Integer.valueOf(r4.optInt("event_tracking_id"));     // Catch: Exception -> L28
        L11:
            r2 = 0;     // Catch: Exception -> L28
        L13:
            if (CommonExtensionsKt.o(r2) > 0) goto L19;
            JSONObject r5 = r1.optJSONObject("ch");     // Catch: Exception -> L28
            if (r5 == null) goto L17;
            int r6 = Integer.valueOf(r5.optInt("event_tracking_id"));     // Catch: Exception -> L28
        L18:
            r2 = r6;
            goto L19
        L17:
            r6 = 0;     // Catch: Exception -> L28
        L19:
            RoomTabItem.Builder r9 = r8.getCh();     // Catch: Exception -> L28
            if (r9 == null) goto L22;
            r9.event_tracking_id(EventTracking.fromValue(CommonExtensionsKt.o(r2)));     // Catch: Exception -> L28
        L22:
            BannerExtDataToGeterOrGifToMe r10 = r8.getGt();     // Catch: Exception -> L28
            if (r10 == null) goto L33;
            RoomTabItem.Builder r11 = r10.getCh();     // Catch: Exception -> L28
            if (r11 == null) goto L34;
            r11.event_tracking_id(EventTracking.fromValue(CommonExtensionsKt.o(r2)));     // Catch: Exception -> L28
            return;
        L34:
            return;
        L33:
            return;
        L28:
            e = move-exception;
            com.yy.base.logger.m.c("BannerExtData", "setEventTrackingId error %s", e, new Object[]{r7});
        }

        @Nullable
        public final BannerExtData a(@NotNull RoomBannerStyleType r4, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r4, "type");
            if (r5 != null) goto L5;
        L8:
            boolean r1 = true;
        L10:
            if (r1 == false) goto L20;
            return null;
        L20:
            BannerExtData r2 = (BannerExtData) com.yy.base.utils.json.a.b(r5, BannerExtData.class);     // Catch: Exception -> L17
            if (r2 != null) goto L15;
            return null;
        L15:
            b(r5, r2);     // Catch: Exception -> L17
            return r2;
        L17:
            e = move-exception;
            com.yy.base.logger.m.c("BannerExtData", "fromJson error %s", e, new Object[]{r5});
            return null;
        L5:
            if (r5.length() == 0) goto L8;
            r1 = false;
            goto L10
        }
    }

    static {
        Companion = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BannerExtData() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    public BannerExtData(@Nullable RoomTabItem.Builder r1, @Nullable BannerExtDataToGeterOrGifToMe r2) {
        this.ch = r1;
        this.gt = r2;
    }

    public /* synthetic */ BannerExtData(RoomTabItem.Builder r2, BannerExtDataToGeterOrGifToMe r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = null;
    L8:
        this(r2, r3);
    }

    public static /* synthetic */ BannerExtData copy$default(BannerExtData r0, RoomTabItem.Builder r1, BannerExtDataToGeterOrGifToMe r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.ch;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.gt;
    L9:
        return r0.copy(r1, r2);
    }

    @Nullable
    public final RoomTabItem.Builder component1() {
        return this.ch;
    }

    @Nullable
    public final BannerExtDataToGeterOrGifToMe component2() {
        return this.gt;
    }

    @NotNull
    public final BannerExtData copy(@Nullable RoomTabItem.Builder r2, @Nullable BannerExtDataToGeterOrGifToMe r3) {
        return new BannerExtData(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof BannerExtData) == true) goto L8;
        return false;
    L8:
        BannerExtData r6 = (BannerExtData) r5;
        if (Intrinsics.c(this.ch, r6.ch) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.gt, r6.gt) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Nullable
    public final RoomTabItem.Builder getCh() {
        return this.ch;
    }

    @Nullable
    public final BannerExtDataToGeterOrGifToMe getGt() {
        return this.gt;
    }

    public int hashCode() {
        RoomTabItem.Builder r0 = this.ch;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        BannerExtDataToGeterOrGifToMe r4 = this.gt;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        return r3 + r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "BannerExtData(ch=" + this.ch + ", gt=" + this.gt + ')';
    }
}
