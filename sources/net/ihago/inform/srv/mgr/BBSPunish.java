package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BBSPunish extends AndroidMessage<BBSPunish, Builder> {
    public static final ProtoAdapter<BBSPunish> ADAPTER = null;
    public static final Parcelable.Creator<BBSPunish> CREATOR = null;
    public static final String DEFAULT_POST_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String post_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> topics;

    public static final class Builder extends Message.Builder<BBSPunish, Builder> {
        public String post_id;
        public List<String> tags;
        public List<String> topics;

        public Builder() {
            this.topics = Internal.newMutableList();
            this.tags = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BBSPunish build() {
            return new BBSPunish(this.post_id, this.topics, this.tags, super.buildUnknownFields());
        }

        public Builder post_id(String r1) {
            this.post_id = r1;
            return this;
        }

        public Builder tags(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }

        public Builder topics(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.topics = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BBSPunish> r0 = ProtoAdapter.newMessageAdapter(BBSPunish.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BBSPunish(String r2, List<String> r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BBSPunish(String r2, List<String> r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.post_id = r2;
        this.topics = Internal.immutableCopyOf("topics", r3);
        this.tags = Internal.immutableCopyOf("tags", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BBSPunish) == true) goto L8;
        return false;
    L8:
        BBSPunish r6 = (BBSPunish) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L17;
        if (this.topics.equals(r6.topics) == false) goto L17;
        if (this.tags.equals(r6.tags) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.post_id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.topics.hashCode()) * 37) + this.tags.hashCode();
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
        r0.post_id = this.post_id;
        r0.topics = Internal.copyOf(this.topics);
        r0.tags = Internal.copyOf(this.tags);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
