package net.ihago.ymicro.api.pkgameactivity;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RankInfo extends AndroidMessage<RankInfo, Builder> {
    public static final ProtoAdapter<RankInfo> ADAPTER = null;
    public static final Parcelable.Creator<RankInfo> CREATOR = null;
    public static final Long DEFAULT_INTEGRAL = null;
    public static final Long DEFAULT_RANKING = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.api.pkgameactivity.DanInfo#ADAPTER", tag = 3)
    public final DanInfo dan;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long integral;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long ranking;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> skin_icon;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 5)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<RankInfo, Builder> {
        public DanInfo dan;
        public long integral;
        public long ranking;
        public List<String> skin_icon;
        public UserInfo user;

        public Builder() {
            this.skin_icon = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RankInfo build() {
            return new RankInfo(Long.valueOf(this.integral), Long.valueOf(this.ranking), this.dan, this.skin_icon, this.user, super.buildUnknownFields());
        }

        public Builder dan(DanInfo r1) {
            this.dan = r1;
            return this;
        }

        public Builder integral(Long r3) {
            this.integral = r3.longValue();
            return this;
        }

        public Builder ranking(Long r3) {
            this.ranking = r3.longValue();
            return this;
        }

        public Builder skin_icon(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.skin_icon = r1;
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RankInfo> r0 = ProtoAdapter.newMessageAdapter(RankInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INTEGRAL = 0L;
        DEFAULT_RANKING = 0L;
    }

    public RankInfo(Long r8, Long r9, DanInfo r10, List<String> r11, UserInfo r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public RankInfo(Long r2, Long r3, DanInfo r4, List<String> r5, UserInfo r6, ByteString r7) {
        super(ADAPTER, r7);
        this.integral = r2;
        this.ranking = r3;
        this.dan = r4;
        this.skin_icon = Internal.immutableCopyOf("skin_icon", r5);
        this.user = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RankInfo) == true) goto L8;
        return false;
    L8:
        RankInfo r6 = (RankInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.integral, r6.integral) == false) goto L21;
        if (Internal.equals(this.ranking, r6.ranking) == false) goto L21;
        if (Internal.equals(this.dan, r6.dan) == false) goto L21;
        if (this.skin_icon.equals(r6.skin_icon) == false) goto L21;
        if (Internal.equals(this.user, r6.user) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.integral;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.ranking;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        DanInfo r9 = this.dan;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.skin_icon.hashCode()) * 37;
        UserInfo r12 = this.user;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.integral = this.integral.longValue();
        r0.ranking = this.ranking.longValue();
        r0.dan = this.dan;
        r0.skin_icon = Internal.copyOf(this.skin_icon);
        r0.user = this.user;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
