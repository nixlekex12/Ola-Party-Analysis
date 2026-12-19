package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BannerShowElement extends AndroidMessage<BannerShowElement, Builder> {
    public static final ProtoAdapter<BannerShowElement> ADAPTER = null;
    public static final Parcelable.Creator<BannerShowElement> CREATOR = null;
    public static final String DEFAULT_BANNER_PIC = "";
    public static final String DEFAULT_EXTRA_MSG = "";
    public static final String DEFAULT_LIST_ENTRANCE_BUTTON = "";
    public static final String DEFAULT_LIST_ENTRANCE_TITLE = "";
    public static final Integer DEFAULT_SOURCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String banner_pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String extra_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String list_entrance_button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String list_entrance_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> list_images;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer source;

    public static final class Builder extends Message.Builder<BannerShowElement, Builder> {
        public String banner_pic;
        public String extra_msg;
        public String list_entrance_button;
        public String list_entrance_title;
        public List<String> list_images;
        public int source;

        public Builder() {
            this.list_images = Internal.newMutableList();
        }

        public Builder banner_pic(String r1) {
            this.banner_pic = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BannerShowElement build() {
            return new BannerShowElement(this.banner_pic, this.list_images, this.list_entrance_title, this.list_entrance_button, Integer.valueOf(this.source), this.extra_msg, super.buildUnknownFields());
        }

        public Builder extra_msg(String r1) {
            this.extra_msg = r1;
            return this;
        }

        public Builder list_entrance_button(String r1) {
            this.list_entrance_button = r1;
            return this;
        }

        public Builder list_entrance_title(String r1) {
            this.list_entrance_title = r1;
            return this;
        }

        public Builder list_images(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.list_images = r1;
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BannerShowElement> r0 = ProtoAdapter.newMessageAdapter(BannerShowElement.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SOURCE = 0;
    }

    public BannerShowElement(String r9, List<String> r10, String r11, String r12, Integer r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public BannerShowElement(String r2, List<String> r3, String r4, String r5, Integer r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.banner_pic = r2;
        this.list_images = Internal.immutableCopyOf("list_images", r3);
        this.list_entrance_title = r4;
        this.list_entrance_button = r5;
        this.source = r6;
        this.extra_msg = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BannerShowElement) == true) goto L8;
        return false;
    L8:
        BannerShowElement r6 = (BannerShowElement) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.banner_pic, r6.banner_pic) == false) goto L23;
        if (this.list_images.equals(r6.list_images) == false) goto L23;
        if (Internal.equals(this.list_entrance_title, r6.list_entrance_title) == false) goto L23;
        if (Internal.equals(this.list_entrance_button, r6.list_entrance_button) == false) goto L23;
        if (Internal.equals(this.source, r6.source) == false) goto L23;
        if (Internal.equals(this.extra_msg, r6.extra_msg) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.banner_pic;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.list_images.hashCode()) * 37;
        String r6 = this.list_entrance_title;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.list_entrance_button;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.source;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.extra_msg;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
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
        r0.banner_pic = this.banner_pic;
        r0.list_images = Internal.copyOf(this.list_images);
        r0.list_entrance_title = this.list_entrance_title;
        r0.list_entrance_button = this.list_entrance_button;
        r0.source = this.source.intValue();
        r0.extra_msg = this.extra_msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
