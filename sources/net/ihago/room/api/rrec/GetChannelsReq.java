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
public final class GetChannelsReq extends AndroidMessage<GetChannelsReq, Builder> {
    public static final ProtoAdapter<GetChannelsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetChannelsReq> CREATOR = null;
    public static final String DEFAULT_CHANNEL = "";
    public static final Integer DEFAULT_TAB = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> rids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer tab;

    public static final class Builder extends Message.Builder<GetChannelsReq, Builder> {
        public String channel;
        public List<String> rids;
        public int tab;

        public Builder() {
            this.rids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetChannelsReq build() {
            return new GetChannelsReq(this.rids, Integer.valueOf(this.tab), this.channel, super.buildUnknownFields());
        }

        public Builder channel(String r1) {
            this.channel = r1;
            return this;
        }

        public Builder rids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.rids = r1;
            return this;
        }

        public Builder tab(Integer r1) {
            this.tab = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetChannelsReq> r0 = ProtoAdapter.newMessageAdapter(GetChannelsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB = 0;
    }

    public GetChannelsReq(List<String> r2, Integer r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetChannelsReq(List<String> r2, Integer r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.rids = Internal.immutableCopyOf("rids", r2);
        this.tab = r3;
        this.channel = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetChannelsReq) == true) goto L8;
        return false;
    L8:
        GetChannelsReq r6 = (GetChannelsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.rids.equals(r6.rids) == false) goto L17;
        if (Internal.equals(this.tab, r6.tab) == false) goto L17;
        if (Internal.equals(this.channel, r6.channel) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.rids.hashCode()) * 37;
        Integer r2 = this.tab;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.channel;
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
        r0.rids = Internal.copyOf(this.rids);
        r0.tab = this.tab.intValue();
        r0.channel = this.channel;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
