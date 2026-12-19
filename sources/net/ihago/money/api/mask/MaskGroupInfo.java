package net.ihago.money.api.mask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MaskGroupInfo extends AndroidMessage<MaskGroupInfo, Builder> {
    public static final ProtoAdapter<MaskGroupInfo> ADAPTER = null;
    public static final Parcelable.Creator<MaskGroupInfo> CREATOR = null;
    public static final String DEFAULT_GROUP_EXPAND_JSON = "";
    public static final Integer DEFAULT_ID = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_SELECTED_THUMB = "";
    public static final String DEFAULT_THUMB = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String group_expand_json;

    @WireField(adapter = "net.ihago.money.api.mask.MaskIconInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<MaskIconInfo> icons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String selected_thumb;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String thumb;

    public static final class Builder extends Message.Builder<MaskGroupInfo, Builder> {
        public String group_expand_json;
        public List<MaskIconInfo> icons;
        public int id;
        public String name;
        public String selected_thumb;
        public String thumb;

        public Builder() {
            this.icons = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MaskGroupInfo build() {
            return new MaskGroupInfo(Integer.valueOf(this.id), this.name, this.thumb, this.selected_thumb, this.group_expand_json, this.icons, super.buildUnknownFields());
        }

        public Builder group_expand_json(String r1) {
            this.group_expand_json = r1;
            return this;
        }

        public Builder icons(List<MaskIconInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.icons = r1;
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder selected_thumb(String r1) {
            this.selected_thumb = r1;
            return this;
        }

        public Builder thumb(String r1) {
            this.thumb = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MaskGroupInfo> r0 = ProtoAdapter.newMessageAdapter(MaskGroupInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
    }

    public MaskGroupInfo(Integer r9, String r10, String r11, String r12, String r13, List<MaskIconInfo> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public MaskGroupInfo(Integer r2, String r3, String r4, String r5, String r6, List<MaskIconInfo> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.id = r2;
        this.name = r3;
        this.thumb = r4;
        this.selected_thumb = r5;
        this.group_expand_json = r6;
        this.icons = Internal.immutableCopyOf("icons", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MaskGroupInfo) == true) goto L8;
        return false;
    L8:
        MaskGroupInfo r6 = (MaskGroupInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L23;
        if (Internal.equals(this.name, r6.name) == false) goto L23;
        if (Internal.equals(this.thumb, r6.thumb) == false) goto L23;
        if (Internal.equals(this.selected_thumb, r6.selected_thumb) == false) goto L23;
        if (Internal.equals(this.group_expand_json, r6.group_expand_json) == false) goto L23;
        if (this.icons.equals(r6.icons) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.thumb;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.selected_thumb;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.group_expand_json;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.icons.hashCode();
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.name = this.name;
        r0.thumb = this.thumb;
        r0.selected_thumb = this.selected_thumb;
        r0.group_expand_json = this.group_expand_json;
        r0.icons = Internal.copyOf(this.icons);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
