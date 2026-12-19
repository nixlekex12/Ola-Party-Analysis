package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetDetailTagListRes extends AndroidMessage<GetDetailTagListRes, Builder> {
    public static final ProtoAdapter<GetDetailTagListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetDetailTagListRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.DetailTagInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<DetailTagInfo> bannerTags;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.DetailTagInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<DetailTagInfo> squareTags;

    public static final class Builder extends Message.Builder<GetDetailTagListRes, Builder> {
        public List<DetailTagInfo> bannerTags;
        public Result result;
        public List<DetailTagInfo> squareTags;

        public Builder() {
            this.bannerTags = Internal.newMutableList();
            this.squareTags = Internal.newMutableList();
        }

        public Builder bannerTags(List<DetailTagInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.bannerTags = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetDetailTagListRes build() {
            return new GetDetailTagListRes(this.result, this.bannerTags, this.squareTags, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder squareTags(List<DetailTagInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.squareTags = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetDetailTagListRes> r0 = ProtoAdapter.newMessageAdapter(GetDetailTagListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetDetailTagListRes(Result r2, List<DetailTagInfo> r3, List<DetailTagInfo> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetDetailTagListRes(Result r2, List<DetailTagInfo> r3, List<DetailTagInfo> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.bannerTags = Internal.immutableCopyOf("bannerTags", r3);
        this.squareTags = Internal.immutableCopyOf("squareTags", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetDetailTagListRes) == true) goto L8;
        return false;
    L8:
        GetDetailTagListRes r6 = (GetDetailTagListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.bannerTags.equals(r6.bannerTags) == false) goto L17;
        if (this.squareTags.equals(r6.squareTags) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.bannerTags.hashCode()) * 37) + this.squareTags.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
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
        r0.bannerTags = Internal.copyOf(this.bannerTags);
        r0.squareTags = Internal.copyOf(this.squareTags);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
