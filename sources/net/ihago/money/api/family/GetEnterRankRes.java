package net.ihago.money.api.family;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEnterRankRes extends AndroidMessage<GetEnterRankRes, Builder> {
    public static final ProtoAdapter<GetEnterRankRes> ADAPTER = null;
    public static final Parcelable.Creator<GetEnterRankRes> CREATOR = null;
    public static final String DEFAULT_JUM_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<CInfo> cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String jum_url;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetEnterRankRes, Builder> {
        public List<CInfo> cinfo;
        public String jum_url;
        public Result result;

        public Builder() {
            this.cinfo = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEnterRankRes build() {
            return new GetEnterRankRes(this.result, this.cinfo, this.jum_url, super.buildUnknownFields());
        }

        public Builder cinfo(List<CInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.cinfo = r1;
            return this;
        }

        public Builder jum_url(String r1) {
            this.jum_url = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetEnterRankRes> r0 = ProtoAdapter.newMessageAdapter(GetEnterRankRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetEnterRankRes(Result r2, List<CInfo> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetEnterRankRes(Result r2, List<CInfo> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.cinfo = Internal.immutableCopyOf("cinfo", r3);
        this.jum_url = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEnterRankRes) == true) goto L8;
        return false;
    L8:
        GetEnterRankRes r6 = (GetEnterRankRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.cinfo.equals(r6.cinfo) == false) goto L17;
        if (Internal.equals(this.jum_url, r6.jum_url) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.cinfo.hashCode()) * 37;
        String r6 = this.jum_url;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.cinfo = Internal.copyOf(this.cinfo);
        r0.jum_url = this.jum_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
