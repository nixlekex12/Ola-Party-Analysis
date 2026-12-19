package net.ihago.money.api.giftpanel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftDescWithComponent extends AndroidMessage<GiftDescWithComponent, Builder> {
    public static final ProtoAdapter<GiftDescWithComponent> ADAPTER = null;
    public static final Parcelable.Creator<GiftDescWithComponent> CREATOR = null;
    public static final Integer DEFAULT_RIGHT_COMPONENT_ID = null;
    public static final String DEFAULT_RIGHT_COMPONENT_PIC = "";
    public static final String DEFAULT_RIGHT_COMPONENT_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final Map<String, String> context_extend;

    @WireField(adapter = "net.ihago.money.api.giftpanel.Context#ADAPTER", tag = 1)
    public final Context left;

    @WireField(adapter = "net.ihago.money.api.giftpanel.Context#ADAPTER", tag = 2)
    public final Context right;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer right_component_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String right_component_pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String right_component_text;

    public static final class Builder extends Message.Builder<GiftDescWithComponent, Builder> {
        public Map<String, String> context_extend;
        public Context left;
        public Context right;
        public int right_component_id;
        public String right_component_pic;
        public String right_component_text;

        public Builder() {
            this.context_extend = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftDescWithComponent build() {
            return new GiftDescWithComponent(this.left, this.right, Integer.valueOf(this.right_component_id), this.right_component_text, this.right_component_pic, this.context_extend, super.buildUnknownFields());
        }

        public Builder context_extend(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.context_extend = r1;
            return this;
        }

        public Builder left(Context r1) {
            this.left = r1;
            return this;
        }

        public Builder right(Context r1) {
            this.right = r1;
            return this;
        }

        public Builder right_component_id(Integer r1) {
            this.right_component_id = r1.intValue();
            return this;
        }

        public Builder right_component_pic(String r1) {
            this.right_component_pic = r1;
            return this;
        }

        public Builder right_component_text(String r1) {
            this.right_component_text = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GiftDescWithComponent> r0 = ProtoAdapter.newMessageAdapter(GiftDescWithComponent.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RIGHT_COMPONENT_ID = 0;
    }

    public GiftDescWithComponent(Context r9, Context r10, Integer r11, String r12, String r13, Map<String, String> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GiftDescWithComponent(Context r2, Context r3, Integer r4, String r5, String r6, Map<String, String> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.left = r2;
        this.right = r3;
        this.right_component_id = r4;
        this.right_component_text = r5;
        this.right_component_pic = r6;
        this.context_extend = Internal.immutableCopyOf("context_extend", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftDescWithComponent) == true) goto L8;
        return false;
    L8:
        GiftDescWithComponent r6 = (GiftDescWithComponent) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.left, r6.left) == false) goto L23;
        if (Internal.equals(this.right, r6.right) == false) goto L23;
        if (Internal.equals(this.right_component_id, r6.right_component_id) == false) goto L23;
        if (Internal.equals(this.right_component_text, r6.right_component_text) == false) goto L23;
        if (Internal.equals(this.right_component_pic, r6.right_component_pic) == false) goto L23;
        if (this.context_extend.equals(r6.context_extend) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Context r2 = this.left;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Context r6 = this.right;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.right_component_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.right_component_text;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.right_component_pic;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.context_extend.hashCode();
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
        r0.left = this.left;
        r0.right = this.right;
        r0.right_component_id = this.right_component_id.intValue();
        r0.right_component_text = this.right_component_text;
        r0.right_component_pic = this.right_component_pic;
        r0.context_extend = Internal.copyOf(this.context_extend);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
