package net.ihago.money.api.dressup;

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
public final class GiftNotify extends AndroidMessage<GiftNotify, Builder> {
    public static final ProtoAdapter<GiftNotify> ADAPTER = null;
    public static final Parcelable.Creator<GiftNotify> CREATOR = null;
    public static final Long DEFAULT_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.LatestRecvLog#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<LatestRecvLog> gift_list;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 2)
    public final UserInfo receiver;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo sender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long ts;

    public static final class Builder extends Message.Builder<GiftNotify, Builder> {
        public List<LatestRecvLog> gift_list;
        public UserInfo receiver;
        public UserInfo sender;
        public long ts;

        public Builder() {
            this.gift_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftNotify build() {
            return new GiftNotify(this.sender, this.receiver, this.gift_list, Long.valueOf(this.ts), super.buildUnknownFields());
        }

        public Builder gift_list(List<LatestRecvLog> r1) {
            Internal.checkElementsNotNull(r1);
            this.gift_list = r1;
            return this;
        }

        public Builder receiver(UserInfo r1) {
            this.receiver = r1;
            return this;
        }

        public Builder sender(UserInfo r1) {
            this.sender = r1;
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GiftNotify> r0 = ProtoAdapter.newMessageAdapter(GiftNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TS = 0L;
    }

    public GiftNotify(UserInfo r7, UserInfo r8, List<LatestRecvLog> r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GiftNotify(UserInfo r2, UserInfo r3, List<LatestRecvLog> r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.sender = r2;
        this.receiver = r3;
        this.gift_list = Internal.immutableCopyOf("gift_list", r4);
        this.ts = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftNotify) == true) goto L8;
        return false;
    L8:
        GiftNotify r6 = (GiftNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.sender, r6.sender) == false) goto L19;
        if (Internal.equals(this.receiver, r6.receiver) == false) goto L19;
        if (this.gift_list.equals(r6.gift_list) == false) goto L19;
        if (Internal.equals(this.ts, r6.ts) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.sender;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserInfo r6 = this.receiver;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.gift_list.hashCode()) * 37;
        Long r9 = this.ts;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sender = this.sender;
        r0.receiver = this.receiver;
        r0.gift_list = Internal.copyOf(this.gift_list);
        r0.ts = this.ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
