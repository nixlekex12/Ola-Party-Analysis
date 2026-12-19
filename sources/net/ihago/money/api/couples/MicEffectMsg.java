package net.ihago.money.api.couples;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MicEffectMsg extends AndroidMessage<MicEffectMsg, Builder> {
    public static final ProtoAdapter<MicEffectMsg> ADAPTER = null;
    public static final Parcelable.Creator<MicEffectMsg> CREATOR = null;
    public static final Long DEFAULT_EFFECT_TTL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long effect_ttl;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 3)
    public final Reward gift;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo my_info;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 2)
    public final UserInfo other_info;

    public static final class Builder extends Message.Builder<MicEffectMsg, Builder> {
        public long effect_ttl;
        public Reward gift;
        public UserInfo my_info;
        public UserInfo other_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MicEffectMsg build() {
            return new MicEffectMsg(this.my_info, this.other_info, this.gift, Long.valueOf(this.effect_ttl), super.buildUnknownFields());
        }

        public Builder effect_ttl(Long r3) {
            this.effect_ttl = r3.longValue();
            return this;
        }

        public Builder gift(Reward r1) {
            this.gift = r1;
            return this;
        }

        public Builder my_info(UserInfo r1) {
            this.my_info = r1;
            return this;
        }

        public Builder other_info(UserInfo r1) {
            this.other_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MicEffectMsg> r0 = ProtoAdapter.newMessageAdapter(MicEffectMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EFFECT_TTL = 0L;
    }

    public MicEffectMsg(UserInfo r7, UserInfo r8, Reward r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public MicEffectMsg(UserInfo r2, UserInfo r3, Reward r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.my_info = r2;
        this.other_info = r3;
        this.gift = r4;
        this.effect_ttl = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MicEffectMsg) == true) goto L8;
        return false;
    L8:
        MicEffectMsg r6 = (MicEffectMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.my_info, r6.my_info) == false) goto L19;
        if (Internal.equals(this.other_info, r6.other_info) == false) goto L19;
        if (Internal.equals(this.gift, r6.gift) == false) goto L19;
        if (Internal.equals(this.effect_ttl, r6.effect_ttl) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.my_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserInfo r6 = this.other_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Reward r9 = this.gift;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.effect_ttl;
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
        r0.my_info = this.my_info;
        r0.other_info = this.other_info;
        r0.gift = this.gift;
        r0.effect_ttl = this.effect_ttl.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
