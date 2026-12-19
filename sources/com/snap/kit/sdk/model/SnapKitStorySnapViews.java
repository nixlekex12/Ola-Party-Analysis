package com.snap.kit.sdk.model;

import com.snap.kit.common.model.DeviceEnvironmentInfo;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class SnapKitStorySnapViews extends Message<SnapKitStorySnapViews, Builder> {
    public static final ProtoAdapter<SnapKitStorySnapViews> ADAPTER = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String app_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String client_id;

    @WireField(adapter = "com.snap.kit.common.model.DeviceEnvironmentInfo#ADAPTER", tag = 1)
    public final DeviceEnvironmentInfo device_environment_info;

    @WireField(adapter = "com.snap.kit.sdk.model.SnapKitStorySnapView#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<SnapKitStorySnapView> views;

    public static final class Builder extends Message.Builder<SnapKitStorySnapViews, Builder> {
        public String app_id;
        public String client_id;
        public DeviceEnvironmentInfo device_environment_info;
        public List<SnapKitStorySnapView> views;

        public Builder() {
            this.views = Internal.newMutableList();
        }

        public Builder app_id(String r1) {
            this.app_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public SnapKitStorySnapViews build() {
            return new SnapKitStorySnapViews(this.device_environment_info, this.client_id, this.app_id, this.views, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder client_id(String r1) {
            this.client_id = r1;
            return this;
        }

        public Builder device_environment_info(DeviceEnvironmentInfo r1) {
            this.device_environment_info = r1;
            return this;
        }

        public Builder views(List<SnapKitStorySnapView> r1) {
            Internal.checkElementsNotNull(r1);
            this.views = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_SnapKitStorySnapViews extends ProtoAdapter<SnapKitStorySnapViews> {
        public ProtoAdapter_SnapKitStorySnapViews() {
            super(FieldEncoding.LENGTH_DELIMITED, SnapKitStorySnapViews.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SnapKitStorySnapViews decode(ProtoReader r7) throws IOException {
            Builder r0 = new Builder();
            long r1 = r7.beginMessage();
        L3:
            int r3 = r7.nextTag();
            if (r3 == (-1)) goto L18;
            if (r3 != 1) goto L8;
            r0.device_environment_info(DeviceEnvironmentInfo.ADAPTER.decode(r7));
            goto L3
        L8:
            if (r3 != 2) goto L10;
            r0.client_id(ProtoAdapter.STRING.decode(r7));
            goto L3
        L10:
            if (r3 != 3) goto L12;
            r0.app_id(ProtoAdapter.STRING.decode(r7));
            goto L3
        L12:
            if (r3 != 4) goto L13;
            r0.views.add(SnapKitStorySnapView.ADAPTER.decode(r7));
            goto L3
        L13:
            FieldEncoding r4 = r7.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r7));
            goto L3
        L18:
            r7.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ SnapKitStorySnapViews decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, SnapKitStorySnapViews r5) throws IOException {
            DeviceEnvironmentInfo.ADAPTER.encodeWithTag(r4, 1, r5.device_environment_info);
            ProtoAdapter<String> r0 = ProtoAdapter.STRING;
            r0.encodeWithTag(r4, 2, r5.client_id);
            r0.encodeWithTag(r4, 3, r5.app_id);
            SnapKitStorySnapView.ADAPTER.asRepeated().encodeWithTag(r4, 4, r5.views);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, SnapKitStorySnapViews r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(SnapKitStorySnapViews r5) {
            int r0 = DeviceEnvironmentInfo.ADAPTER.encodedSizeWithTag(1, r5.device_environment_info);
            ProtoAdapter<String> r1 = ProtoAdapter.STRING;
            return (((r0 + r1.encodedSizeWithTag(2, r5.client_id)) + r1.encodedSizeWithTag(3, r5.app_id)) + SnapKitStorySnapView.ADAPTER.asRepeated().encodedSizeWithTag(4, r5.views)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(SnapKitStorySnapViews r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public SnapKitStorySnapViews redact2(SnapKitStorySnapViews r3) {
            Builder r4 = r3.newBuilder();
            DeviceEnvironmentInfo r0 = r4.device_environment_info;
            if (r0 == null) goto L5;
            r4.device_environment_info = DeviceEnvironmentInfo.ADAPTER.redact(r0);
        L5:
            Internal.redactElements(r4.views, SnapKitStorySnapView.ADAPTER);
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ SnapKitStorySnapViews redact(SnapKitStorySnapViews r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_SnapKitStorySnapViews();
    }

    public SnapKitStorySnapViews(DeviceEnvironmentInfo r7, String r8, String r9, List<SnapKitStorySnapView> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SnapKitStorySnapViews(DeviceEnvironmentInfo r2, String r3, String r4, List<SnapKitStorySnapView> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.device_environment_info = r2;
        this.client_id = r3;
        this.app_id = r4;
        this.views = Internal.immutableCopyOf("views", r5);
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SnapKitStorySnapViews) == true) goto L8;
        return false;
    L8:
        SnapKitStorySnapViews r6 = (SnapKitStorySnapViews) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.device_environment_info, r6.device_environment_info) == false) goto L19;
        if (Internal.equals(this.client_id, r6.client_id) == false) goto L19;
        if (Internal.equals(this.app_id, r6.app_id) == false) goto L19;
        if (this.views.equals(r6.views) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        DeviceEnvironmentInfo r2 = this.device_environment_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.client_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.app_id;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.views.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.device_environment_info = this.device_environment_info;
        r0.client_id = this.client_id;
        r0.app_id = this.app_id;
        r0.views = Internal.copyOf("views", this.views);
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        if (this.device_environment_info == null) goto L6;
        r0.append(", device_environment_info=");
        r0.append(this.device_environment_info);
    L6:
        if (this.client_id == null) goto L9;
        r0.append(", client_id=");
        r0.append(this.client_id);
    L9:
        if (this.app_id == null) goto L12;
        r0.append(", app_id=");
        r0.append(this.app_id);
    L12:
        if (this.views.isEmpty() == true) goto L14;
        r0.append(", views=");
        r0.append(this.views);
    L14:
        StringBuilder r1 = r0.replace(0, 2, "SnapKitStorySnapViews{");
        r1.append('}');
        return r1.toString();
    }
}
