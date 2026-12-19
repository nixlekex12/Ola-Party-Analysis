package net.ihago.room.srv.navigationbar;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class IconInfo extends AndroidMessage<IconInfo, Builder> {
    public static final ProtoAdapter<IconInfo> ADAPTER = null;
    public static final Parcelable.Creator<IconInfo> CREATOR = null;
    public static final String DEFAULT_CONTENT = "";
    public static final String DEFAULT_CONTENT_COLOR = "";
    public static final Integer DEFAULT_ICON_TYPE = null;
    public static final String DEFAULT_SELECTED_ICON_URL = "";
    public static final String DEFAULT_SVGA_URL = "";
    public static final String DEFAULT_UNSELECTED_CONTENT_COLOR = "";
    public static final String DEFAULT_UNSELECTED_ICON_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String content_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer icon_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> multi_contents;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String selected_icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String svga_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String unselected_content_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String unselected_icon_url;

    public static final class Builder extends Message.Builder<IconInfo, Builder> {
        public String content;
        public String content_color;
        public int icon_type;
        public Map<String, String> multi_contents;
        public String selected_icon_url;
        public String svga_url;
        public String unselected_content_color;
        public String unselected_icon_url;

        public Builder() {
            this.multi_contents = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IconInfo build() {
            return new IconInfo(Integer.valueOf(this.icon_type), this.selected_icon_url, this.unselected_icon_url, this.svga_url, this.multi_contents, this.content_color, this.content, this.unselected_content_color, super.buildUnknownFields());
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder content_color(String r1) {
            this.content_color = r1;
            return this;
        }

        public Builder icon_type(Integer r1) {
            this.icon_type = r1.intValue();
            return this;
        }

        public Builder multi_contents(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.multi_contents = r1;
            return this;
        }

        public Builder selected_icon_url(String r1) {
            this.selected_icon_url = r1;
            return this;
        }

        public Builder svga_url(String r1) {
            this.svga_url = r1;
            return this;
        }

        public Builder unselected_content_color(String r1) {
            this.unselected_content_color = r1;
            return this;
        }

        public Builder unselected_icon_url(String r1) {
            this.unselected_icon_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<IconInfo> r0 = ProtoAdapter.newMessageAdapter(IconInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ICON_TYPE = 0;
    }

    public IconInfo(Integer r11, String r12, String r13, String r14, Map<String, String> r15, String r16, String r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public IconInfo(Integer r2, String r3, String r4, String r5, Map<String, String> r6, String r7, String r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.icon_type = r2;
        this.selected_icon_url = r3;
        this.unselected_icon_url = r4;
        this.svga_url = r5;
        this.multi_contents = Internal.immutableCopyOf("multi_contents", r6);
        this.content_color = r7;
        this.content = r8;
        this.unselected_content_color = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IconInfo) == true) goto L8;
        return false;
    L8:
        IconInfo r6 = (IconInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.icon_type, r6.icon_type) == false) goto L27;
        if (Internal.equals(this.selected_icon_url, r6.selected_icon_url) == false) goto L27;
        if (Internal.equals(this.unselected_icon_url, r6.unselected_icon_url) == false) goto L27;
        if (Internal.equals(this.svga_url, r6.svga_url) == false) goto L27;
        if (this.multi_contents.equals(r6.multi_contents) == false) goto L27;
        if (Internal.equals(this.content_color, r6.content_color) == false) goto L27;
        if (Internal.equals(this.content, r6.content) == false) goto L27;
        if (Internal.equals(this.unselected_content_color, r6.unselected_content_color) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.icon_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.selected_icon_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.unselected_icon_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.svga_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.multi_contents.hashCode()) * 37;
        String r15 = this.content_color;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.content;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.unselected_content_color;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.icon_type = this.icon_type.intValue();
        r0.selected_icon_url = this.selected_icon_url;
        r0.unselected_icon_url = this.unselected_icon_url;
        r0.svga_url = this.svga_url;
        r0.multi_contents = Internal.copyOf(this.multi_contents);
        r0.content_color = this.content_color;
        r0.content = this.content;
        r0.unselected_content_color = this.unselected_content_color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
