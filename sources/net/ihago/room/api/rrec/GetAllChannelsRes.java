package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAllChannelsRes extends AndroidMessage<GetAllChannelsRes, Builder> {
    public static final ProtoAdapter<GetAllChannelsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAllChannelsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> good_cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> new_cids;

    public static final class Builder extends Message.Builder<GetAllChannelsRes, Builder> {
        public List<String> cids;
        public List<String> good_cids;
        public List<String> new_cids;

        public Builder() {
            this.cids = Internal.newMutableList();
            this.new_cids = Internal.newMutableList();
            this.good_cids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAllChannelsRes build() {
            return new GetAllChannelsRes(this.cids, this.new_cids, this.good_cids, super.buildUnknownFields());
        }

        public Builder cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cids = r1;
            return this;
        }

        public Builder good_cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.good_cids = r1;
            return this;
        }

        public Builder new_cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.new_cids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetAllChannelsRes> r0 = ProtoAdapter.newMessageAdapter(GetAllChannelsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetAllChannelsRes(List<String> r2, List<String> r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetAllChannelsRes(List<String> r2, List<String> r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.cids = Internal.immutableCopyOf("cids", r2);
        this.new_cids = Internal.immutableCopyOf("new_cids", r3);
        this.good_cids = Internal.immutableCopyOf("good_cids", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAllChannelsRes) == true) goto L8;
        return false;
    L8:
        GetAllChannelsRes r6 = (GetAllChannelsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.cids.equals(r6.cids) == false) goto L17;
        if (this.new_cids.equals(r6.new_cids) == false) goto L17;
        if (this.good_cids.equals(r6.good_cids) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (((((unknownFields().hashCode() * 37) + this.cids.hashCode()) * 37) + this.new_cids.hashCode()) * 37) + this.good_cids.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cids = Internal.copyOf(this.cids);
        r0.new_cids = Internal.copyOf(this.new_cids);
        r0.good_cids = Internal.copyOf(this.good_cids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
