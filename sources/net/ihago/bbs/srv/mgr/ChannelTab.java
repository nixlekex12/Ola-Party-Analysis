package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
import pageitem.Tab;

/* JADX INFO: loaded from: classes10.dex */
public final class ChannelTab extends AndroidMessage<ChannelTab, Builder> {
    public static final ProtoAdapter<ChannelTab> ADAPTER = null;
    public static final Parcelable.Creator<ChannelTab> CREATOR = null;
    public static final String DEFAULT_TAG_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.Channel#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Channel> channels;

    @WireField(adapter = "pageitem.Tab#ADAPTER", tag = 1)
    public final Tab tab;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String tag_id;

    public static final class Builder extends Message.Builder<ChannelTab, Builder> {
        public List<Channel> channels;
        public Tab tab;
        public String tag_id;

        public Builder() {
            this.channels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelTab build() {
            return new ChannelTab(this.tab, this.tag_id, this.channels, super.buildUnknownFields());
        }

        public Builder channels(List<Channel> r1) {
            Internal.checkElementsNotNull(r1);
            this.channels = r1;
            return this;
        }

        public Builder tab(Tab r1) {
            this.tab = r1;
            return this;
        }

        public Builder tag_id(String r1) {
            this.tag_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelTab> r0 = ProtoAdapter.newMessageAdapter(ChannelTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ChannelTab(Tab r2, String r3, List<Channel> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ChannelTab(Tab r2, String r3, List<Channel> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.tab = r2;
        this.tag_id = r3;
        this.channels = Internal.immutableCopyOf("channels", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelTab) == true) goto L8;
        return false;
    L8:
        ChannelTab r6 = (ChannelTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.tab, r6.tab) == false) goto L17;
        if (Internal.equals(this.tag_id, r6.tag_id) == false) goto L17;
        if (this.channels.equals(r6.channels) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Tab r2 = this.tab;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.tag_id;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.channels.hashCode();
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
        r0.tab = this.tab;
        r0.tag_id = this.tag_id;
        r0.channels = Internal.copyOf(this.channels);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
