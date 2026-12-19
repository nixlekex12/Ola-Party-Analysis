package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetHistoryChannelReq extends AndroidMessage<GetHistoryChannelReq, Builder> {
    public static final ProtoAdapter<GetHistoryChannelReq> ADAPTER = null;
    public static final Parcelable.Creator<GetHistoryChannelReq> CREATOR = null;
    public static final Boolean DEFAULT_RET_NEED_SORTED = null;
    public static final Boolean DEFAULT_RET_TOP_ONLINES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean ret_need_sorted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean ret_top_onlines;

    public static final class Builder extends Message.Builder<GetHistoryChannelReq, Builder> {
        public List<String> cids;
        public boolean ret_need_sorted;
        public boolean ret_top_onlines;

        public Builder() {
            this.cids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHistoryChannelReq build() {
            return new GetHistoryChannelReq(this.cids, Boolean.valueOf(this.ret_top_onlines), Boolean.valueOf(this.ret_need_sorted), super.buildUnknownFields());
        }

        public Builder cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cids = r1;
            return this;
        }

        public Builder ret_need_sorted(Boolean r1) {
            this.ret_need_sorted = r1.booleanValue();
            return this;
        }

        public Builder ret_top_onlines(Boolean r1) {
            this.ret_top_onlines = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetHistoryChannelReq> r0 = ProtoAdapter.newMessageAdapter(GetHistoryChannelReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_RET_TOP_ONLINES = r1;
        DEFAULT_RET_NEED_SORTED = r1;
    }

    public GetHistoryChannelReq(List<String> r2, Boolean r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetHistoryChannelReq(List<String> r2, Boolean r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.cids = Internal.immutableCopyOf("cids", r2);
        this.ret_top_onlines = r3;
        this.ret_need_sorted = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHistoryChannelReq) == true) goto L8;
        return false;
    L8:
        GetHistoryChannelReq r6 = (GetHistoryChannelReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.cids.equals(r6.cids) == false) goto L17;
        if (Internal.equals(this.ret_top_onlines, r6.ret_top_onlines) == false) goto L17;
        if (Internal.equals(this.ret_need_sorted, r6.ret_need_sorted) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.cids.hashCode()) * 37;
        Boolean r2 = this.ret_top_onlines;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.ret_need_sorted;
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
        r0.cids = Internal.copyOf(this.cids);
        r0.ret_top_onlines = this.ret_top_onlines.booleanValue();
        r0.ret_need_sorted = this.ret_need_sorted.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
