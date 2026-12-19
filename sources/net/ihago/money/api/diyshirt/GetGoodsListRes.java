package net.ihago.money.api.diyshirt;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGoodsListRes extends AndroidMessage<GetGoodsListRes, Builder> {
    public static final ProtoAdapter<GetGoodsListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGoodsListRes> CREATOR = null;
    public static final Boolean DEFAULT_HAS_MORE = null;
    public static final String DEFAULT_REQ_NO = "";
    public static final Integer DEFAULT_REQ_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean has_more;

    @WireField(adapter = "net.ihago.money.api.diyshirt.GoodsSummary#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<GoodsSummary> list;

    @WireField(adapter = "common.Page#ADAPTER", tag = 4)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String req_no;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer req_type;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetGoodsListRes, Builder> {
        public boolean has_more;
        public List<GoodsSummary> list;
        public Page page;
        public String req_no;
        public int req_type;
        public Result result;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGoodsListRes build() {
            return new GetGoodsListRes(this.result, Integer.valueOf(this.req_type), this.req_no, this.page, Boolean.valueOf(this.has_more), this.list, super.buildUnknownFields());
        }

        public Builder has_more(Boolean r1) {
            this.has_more = r1.booleanValue();
            return this;
        }

        public Builder list(List<GoodsSummary> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder req_no(String r1) {
            this.req_no = r1;
            return this;
        }

        public Builder req_type(Integer r1) {
            this.req_type = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGoodsListRes> r0 = ProtoAdapter.newMessageAdapter(GetGoodsListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REQ_TYPE = 0;
        DEFAULT_HAS_MORE = Boolean.FALSE;
    }

    public GetGoodsListRes(Result r9, Integer r10, String r11, Page r12, Boolean r13, List<GoodsSummary> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetGoodsListRes(Result r2, Integer r3, String r4, Page r5, Boolean r6, List<GoodsSummary> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.req_type = r3;
        this.req_no = r4;
        this.page = r5;
        this.has_more = r6;
        this.list = Internal.immutableCopyOf("list", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGoodsListRes) == true) goto L8;
        return false;
    L8:
        GetGoodsListRes r6 = (GetGoodsListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.req_type, r6.req_type) == false) goto L23;
        if (Internal.equals(this.req_no, r6.req_no) == false) goto L23;
        if (Internal.equals(this.page, r6.page) == false) goto L23;
        if (Internal.equals(this.has_more, r6.has_more) == false) goto L23;
        if (this.list.equals(r6.list) == false) goto L23;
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
        Integer r6 = this.req_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.req_no;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Page r12 = this.page;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.has_more;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.list.hashCode();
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
        r0.req_type = this.req_type.intValue();
        r0.req_no = this.req_no;
        r0.page = this.page;
        r0.has_more = this.has_more.booleanValue();
        r0.list = Internal.copyOf(this.list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
