package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class IsAlmostDisbandRes extends AndroidMessage<IsAlmostDisbandRes, Builder> {
    public static final ProtoAdapter<IsAlmostDisbandRes> ADAPTER = null;
    public static final Parcelable.Creator<IsAlmostDisbandRes> CREATOR = null;
    public static final String DEFAULT_URL = "";
    public static final Boolean DEFAULT_WILL_DISBAND = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean will_disband;

    public static final class Builder extends Message.Builder<IsAlmostDisbandRes, Builder> {
        public Result result;
        public String url;
        public boolean will_disband;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IsAlmostDisbandRes build() {
            return new IsAlmostDisbandRes(this.result, Boolean.valueOf(this.will_disband), this.url, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder will_disband(Boolean r1) {
            this.will_disband = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<IsAlmostDisbandRes> r0 = ProtoAdapter.newMessageAdapter(IsAlmostDisbandRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WILL_DISBAND = Boolean.FALSE;
    }

    public IsAlmostDisbandRes(Result r2, Boolean r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public IsAlmostDisbandRes(Result r2, Boolean r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.will_disband = r3;
        this.url = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IsAlmostDisbandRes) == true) goto L8;
        return false;
    L8:
        IsAlmostDisbandRes r6 = (IsAlmostDisbandRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.will_disband, r6.will_disband) == false) goto L17;
        if (Internal.equals(this.url, r6.url) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.will_disband;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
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
        r0.result = this.result;
        r0.will_disband = this.will_disband.booleanValue();
        r0.url = this.url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
