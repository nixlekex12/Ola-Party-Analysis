package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyModifyLimitRes extends AndroidMessage<GetFamilyModifyLimitRes, Builder> {
    public static final ProtoAdapter<GetFamilyModifyLimitRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyModifyLimitRes> CREATOR = null;
    public static final Long DEFAULT_AVATAR_REMAIN_COUNT = null;
    public static final String DEFAULT_AVATAR_TOAST = "";
    public static final Long DEFAULT_NAME_REMAIN_COUNT = null;
    public static final String DEFAULT_NAME_TOAST = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long avatar_remain_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String avatar_toast;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long name_remain_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String name_toast;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetFamilyModifyLimitRes, Builder> {
        public long avatar_remain_count;
        public String avatar_toast;
        public long name_remain_count;
        public String name_toast;
        public Result result;

        public Builder() {
        }

        public Builder avatar_remain_count(Long r3) {
            this.avatar_remain_count = r3.longValue();
            return this;
        }

        public Builder avatar_toast(String r1) {
            this.avatar_toast = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyModifyLimitRes build() {
            return new GetFamilyModifyLimitRes(this.result, Long.valueOf(this.avatar_remain_count), Long.valueOf(this.name_remain_count), this.avatar_toast, this.name_toast, super.buildUnknownFields());
        }

        public Builder name_remain_count(Long r3) {
            this.name_remain_count = r3.longValue();
            return this;
        }

        public Builder name_toast(String r1) {
            this.name_toast = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyModifyLimitRes> r0 = ProtoAdapter.newMessageAdapter(GetFamilyModifyLimitRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AVATAR_REMAIN_COUNT = 0L;
        DEFAULT_NAME_REMAIN_COUNT = 0L;
    }

    public GetFamilyModifyLimitRes(Result r8, Long r9, Long r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetFamilyModifyLimitRes(Result r2, Long r3, Long r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.avatar_remain_count = r3;
        this.name_remain_count = r4;
        this.avatar_toast = r5;
        this.name_toast = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyModifyLimitRes) == true) goto L8;
        return false;
    L8:
        GetFamilyModifyLimitRes r6 = (GetFamilyModifyLimitRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.avatar_remain_count, r6.avatar_remain_count) == false) goto L21;
        if (Internal.equals(this.name_remain_count, r6.name_remain_count) == false) goto L21;
        if (Internal.equals(this.avatar_toast, r6.avatar_toast) == false) goto L21;
        if (Internal.equals(this.name_toast, r6.name_toast) == false) goto L21;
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
        Long r6 = this.avatar_remain_count;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.name_remain_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.avatar_toast;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.name_toast;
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
        r0.avatar_remain_count = this.avatar_remain_count.longValue();
        r0.name_remain_count = this.name_remain_count.longValue();
        r0.avatar_toast = this.avatar_toast;
        r0.name_toast = this.name_toast;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
