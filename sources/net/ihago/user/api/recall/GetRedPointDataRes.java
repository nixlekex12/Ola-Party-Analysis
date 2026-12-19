package net.ihago.user.api.recall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRedPointDataRes extends AndroidMessage<GetRedPointDataRes, Builder> {
    public static final ProtoAdapter<GetRedPointDataRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRedPointDataRes> CREATOR = null;
    public static final Long DEFAULT_GIFT_NUM = null;
    public static final String DEFAULT_LINK = "";
    public static final Boolean DEFAULT_SHOW = null;
    public static final Long DEFAULT_WAIT_RECALL_NUM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long gift_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String link;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean show;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long wait_recall_num;

    public static final class Builder extends Message.Builder<GetRedPointDataRes, Builder> {
        public long gift_num;
        public String link;
        public Result result;
        public boolean show;
        public long wait_recall_num;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRedPointDataRes build() {
            return new GetRedPointDataRes(this.result, Boolean.valueOf(this.show), Long.valueOf(this.wait_recall_num), Long.valueOf(this.gift_num), this.link, super.buildUnknownFields());
        }

        public Builder gift_num(Long r3) {
            this.gift_num = r3.longValue();
            return this;
        }

        public Builder link(String r1) {
            this.link = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show(Boolean r1) {
            this.show = r1.booleanValue();
            return this;
        }

        public Builder wait_recall_num(Long r3) {
            this.wait_recall_num = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRedPointDataRes> r0 = ProtoAdapter.newMessageAdapter(GetRedPointDataRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOW = Boolean.FALSE;
        DEFAULT_WAIT_RECALL_NUM = 0L;
        DEFAULT_GIFT_NUM = 0L;
    }

    public GetRedPointDataRes(Result r8, Boolean r9, Long r10, Long r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetRedPointDataRes(Result r2, Boolean r3, Long r4, Long r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.show = r3;
        this.wait_recall_num = r4;
        this.gift_num = r5;
        this.link = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRedPointDataRes) == true) goto L8;
        return false;
    L8:
        GetRedPointDataRes r6 = (GetRedPointDataRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.show, r6.show) == false) goto L21;
        if (Internal.equals(this.wait_recall_num, r6.wait_recall_num) == false) goto L21;
        if (Internal.equals(this.gift_num, r6.gift_num) == false) goto L21;
        if (Internal.equals(this.link, r6.link) == false) goto L21;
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
        Boolean r6 = this.show;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.wait_recall_num;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.gift_num;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.link;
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
        r0.show = this.show.booleanValue();
        r0.wait_recall_num = this.wait_recall_num.longValue();
        r0.gift_num = this.gift_num.longValue();
        r0.link = this.link;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
