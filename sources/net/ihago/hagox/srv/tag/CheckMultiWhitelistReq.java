package net.ihago.hagox.srv.tag;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CheckMultiWhitelistReq extends AndroidMessage<CheckMultiWhitelistReq, Builder> {
    public static final ProtoAdapter<CheckMultiWhitelistReq> ADAPTER = null;
    public static final Parcelable.Creator<CheckMultiWhitelistReq> CREATOR = null;
    public static final String DEFAULT_SCENE_ID = "";
    public static final String DEFAULT_SUBJECT_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.hagox.srv.tag.Resource#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Resource> resources;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String scene_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String subject_id;

    public static final class Builder extends Message.Builder<CheckMultiWhitelistReq, Builder> {
        public List<Resource> resources;
        public String scene_id;
        public String subject_id;

        public Builder() {
            this.resources = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CheckMultiWhitelistReq build() {
            return new CheckMultiWhitelistReq(this.scene_id, this.resources, this.subject_id, super.buildUnknownFields());
        }

        public Builder resources(List<Resource> r1) {
            Internal.checkElementsNotNull(r1);
            this.resources = r1;
            return this;
        }

        public Builder scene_id(String r1) {
            this.scene_id = r1;
            return this;
        }

        public Builder subject_id(String r1) {
            this.subject_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CheckMultiWhitelistReq> r0 = ProtoAdapter.newMessageAdapter(CheckMultiWhitelistReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CheckMultiWhitelistReq(String r2, List<Resource> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public CheckMultiWhitelistReq(String r2, List<Resource> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.scene_id = r2;
        this.resources = Internal.immutableCopyOf("resources", r3);
        this.subject_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CheckMultiWhitelistReq) == true) goto L8;
        return false;
    L8:
        CheckMultiWhitelistReq r6 = (CheckMultiWhitelistReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.scene_id, r6.scene_id) == false) goto L17;
        if (this.resources.equals(r6.resources) == false) goto L17;
        if (Internal.equals(this.subject_id, r6.subject_id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.scene_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.resources.hashCode()) * 37;
        String r6 = this.subject_id;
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
        r0.scene_id = this.scene_id;
        r0.resources = Internal.copyOf(this.resources);
        r0.subject_id = this.subject_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
