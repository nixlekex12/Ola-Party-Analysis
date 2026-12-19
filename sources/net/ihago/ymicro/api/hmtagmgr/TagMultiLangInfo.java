package net.ihago.ymicro.api.hmtagmgr;

import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TagMultiLangInfo extends AndroidMessage<TagMultiLangInfo, Builder> {
    public static final ProtoAdapter<TagMultiLangInfo> ADAPTER = null;
    public static final Parcelable.Creator<TagMultiLangInfo> CREATOR = null;
    public static final Integer DEFAULT_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> name;

    public static final class Builder extends Message.Builder<TagMultiLangInfo, Builder> {
        public Map<String, String> icon;
        public int id;
        public Map<String, String> name;

        public Builder() {
            this.name = Internal.newMutableMap();
            this.icon = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TagMultiLangInfo build() {
            return new TagMultiLangInfo(Integer.valueOf(this.id), this.name, this.icon, super.buildUnknownFields());
        }

        public Builder icon(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.icon = r1;
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder name(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TagMultiLangInfo> r0 = ProtoAdapter.newMessageAdapter(TagMultiLangInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
    }

    public TagMultiLangInfo(Integer r2, Map<String, String> r3, Map<String, String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public TagMultiLangInfo(Integer r2, Map<String, String> r3, Map<String, String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.id = r2;
        this.name = Internal.immutableCopyOf("name", r3);
        this.icon = Internal.immutableCopyOf(RemoteMessageConst.Notification.ICON, r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TagMultiLangInfo) == true) goto L8;
        return false;
    L8:
        TagMultiLangInfo r6 = (TagMultiLangInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L17;
        if (this.name.equals(r6.name) == false) goto L17;
        if (this.icon.equals(r6.icon) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.name.hashCode()) * 37) + this.icon.hashCode();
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
        r0.id = this.id.intValue();
        r0.name = Internal.copyOf(this.name);
        r0.icon = Internal.copyOf(this.icon);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
