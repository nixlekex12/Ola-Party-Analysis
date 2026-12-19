package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBanInfoForCProxyRes extends AndroidMessage<GetBanInfoForCProxyRes, Builder> {
    public static final ProtoAdapter<GetBanInfoForCProxyRes> ADAPTER = null;
    public static final Parcelable.Creator<GetBanInfoForCProxyRes> CREATOR = null;
    public static final Boolean DEFAULT_BANED_ACTION = null;
    public static final Boolean DEFAULT_FORCE_UPDATE = null;
    public static final ByteString DEFAULT_PB_MSG = null;
    public static final Boolean DEFAULT_TS_EXPIRE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean baned_action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean force_update;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 11)
    public final ByteString pb_msg;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean ts_expire;

    public static final class Builder extends Message.Builder<GetBanInfoForCProxyRes, Builder> {
        public boolean baned_action;
        public boolean force_update;
        public ByteString pb_msg;
        public Result result;
        public boolean ts_expire;

        public Builder() {
        }

        public Builder baned_action(Boolean r1) {
            this.baned_action = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBanInfoForCProxyRes build() {
            return new GetBanInfoForCProxyRes(this.result, this.pb_msg, Boolean.valueOf(this.force_update), Boolean.valueOf(this.ts_expire), Boolean.valueOf(this.baned_action), super.buildUnknownFields());
        }

        public Builder force_update(Boolean r1) {
            this.force_update = r1.booleanValue();
            return this;
        }

        public Builder pb_msg(ByteString r1) {
            this.pb_msg = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder ts_expire(Boolean r1) {
            this.ts_expire = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetBanInfoForCProxyRes> r0 = ProtoAdapter.newMessageAdapter(GetBanInfoForCProxyRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PB_MSG = ByteString.EMPTY;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_FORCE_UPDATE = r1;
        DEFAULT_TS_EXPIRE = r1;
        DEFAULT_BANED_ACTION = r1;
    }

    public GetBanInfoForCProxyRes(Result r8, ByteString r9, Boolean r10, Boolean r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetBanInfoForCProxyRes(Result r2, ByteString r3, Boolean r4, Boolean r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.pb_msg = r3;
        this.force_update = r4;
        this.ts_expire = r5;
        this.baned_action = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBanInfoForCProxyRes) == true) goto L8;
        return false;
    L8:
        GetBanInfoForCProxyRes r6 = (GetBanInfoForCProxyRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.pb_msg, r6.pb_msg) == false) goto L21;
        if (Internal.equals(this.force_update, r6.force_update) == false) goto L21;
        if (Internal.equals(this.ts_expire, r6.ts_expire) == false) goto L21;
        if (Internal.equals(this.baned_action, r6.baned_action) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ByteString r6 = this.pb_msg;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.force_update;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.ts_expire;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.baned_action;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.pb_msg = this.pb_msg;
        r0.force_update = this.force_update.booleanValue();
        r0.ts_expire = this.ts_expire.booleanValue();
        r0.baned_action = this.baned_action.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
