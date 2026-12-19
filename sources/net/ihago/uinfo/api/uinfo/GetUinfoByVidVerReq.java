package net.ihago.uinfo.api.uinfo;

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
public final class GetUinfoByVidVerReq extends AndroidMessage<GetUinfoByVidVerReq, Builder> {
    public static final ProtoAdapter<GetUinfoByVidVerReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUinfoByVidVerReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 2)
    public final UserInfo selector;

    @WireField(adapter = "net.ihago.uinfo.api.uinfo.VIDVer#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<VIDVer> vids;

    public static final class Builder extends Message.Builder<GetUinfoByVidVerReq, Builder> {
        public UserInfo selector;
        public List<VIDVer> vids;

        public Builder() {
            this.vids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUinfoByVidVerReq build() {
            return new GetUinfoByVidVerReq(this.vids, this.selector, super.buildUnknownFields());
        }

        public Builder selector(UserInfo r1) {
            this.selector = r1;
            return this;
        }

        public Builder vids(List<VIDVer> r1) {
            Internal.checkElementsNotNull(r1);
            this.vids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUinfoByVidVerReq> r0 = ProtoAdapter.newMessageAdapter(GetUinfoByVidVerReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetUinfoByVidVerReq(List<VIDVer> r2, UserInfo r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetUinfoByVidVerReq(List<VIDVer> r2, UserInfo r3, ByteString r4) {
        super(ADAPTER, r4);
        this.vids = Internal.immutableCopyOf("vids", r2);
        this.selector = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUinfoByVidVerReq) == true) goto L8;
        return false;
    L8:
        GetUinfoByVidVerReq r6 = (GetUinfoByVidVerReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.vids.equals(r6.vids) == false) goto L15;
        if (Internal.equals(this.selector, r6.selector) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.vids.hashCode()) * 37;
        UserInfo r2 = this.selector;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.vids = Internal.copyOf(this.vids);
        r0.selector = this.selector;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
