package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TagInfo extends AndroidMessage<TagInfo, Builder> {
    public static final ProtoAdapter<TagInfo> ADAPTER = null;
    public static final Parcelable.Creator<TagInfo> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final Map<String, String> tagMap;

    public static final class Builder extends Message.Builder<TagInfo, Builder> {
        public Map<String, String> tagMap;

        public Builder() {
            this.tagMap = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TagInfo build() {
            return new TagInfo(this.tagMap, super.buildUnknownFields());
        }

        public Builder tagMap(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tagMap = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TagInfo> r0 = ProtoAdapter.newMessageAdapter(TagInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public TagInfo(Map<String, String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public TagInfo(Map<String, String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.tagMap = Internal.immutableCopyOf("tagMap", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TagInfo) == true) goto L8;
        return false;
    L8:
        TagInfo r6 = (TagInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.tagMap.equals(r6.tagMap) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.tagMap.hashCode();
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
        r0.tagMap = Internal.copyOf(this.tagMap);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
