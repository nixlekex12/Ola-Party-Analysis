package net.ihago.money.api.couples;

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
public final class GetMeCpListRes extends AndroidMessage<GetMeCpListRes, Builder> {
    public static final ProtoAdapter<GetMeCpListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMeCpListRes> CREATOR = null;
    public static final String DEFAULT_JUMP_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.couples.CpStatusInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<CpStatusInfo> cp_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> cp_nest_bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String jump_url;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMeCpListRes, Builder> {
        public List<CpStatusInfo> cp_list;
        public List<String> cp_nest_bg_url;
        public String jump_url;
        public Page page;
        public Result result;

        public Builder() {
            this.cp_list = Internal.newMutableList();
            this.cp_nest_bg_url = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMeCpListRes build() {
            return new GetMeCpListRes(this.result, this.page, this.cp_list, this.cp_nest_bg_url, this.jump_url, super.buildUnknownFields());
        }

        public Builder cp_list(List<CpStatusInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.cp_list = r1;
            return this;
        }

        public Builder cp_nest_bg_url(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cp_nest_bg_url = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMeCpListRes> r0 = ProtoAdapter.newMessageAdapter(GetMeCpListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMeCpListRes(Result r8, Page r9, List<CpStatusInfo> r10, List<String> r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetMeCpListRes(Result r2, Page r3, List<CpStatusInfo> r4, List<String> r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.page = r3;
        this.cp_list = Internal.immutableCopyOf("cp_list", r4);
        this.cp_nest_bg_url = Internal.immutableCopyOf("cp_nest_bg_url", r5);
        this.jump_url = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMeCpListRes) == true) goto L8;
        return false;
    L8:
        GetMeCpListRes r6 = (GetMeCpListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (this.cp_list.equals(r6.cp_list) == false) goto L21;
        if (this.cp_nest_bg_url.equals(r6.cp_nest_bg_url) == false) goto L21;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L21;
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
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this.cp_list.hashCode()) * 37) + this.cp_nest_bg_url.hashCode()) * 37;
        String r9 = this.jump_url;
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
        r0.page = this.page;
        r0.cp_list = Internal.copyOf(this.cp_list);
        r0.cp_nest_bg_url = Internal.copyOf(this.cp_nest_bg_url);
        r0.jump_url = this.jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
