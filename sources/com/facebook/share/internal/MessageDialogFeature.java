package com.facebook.share.internal;

/* JADX INFO: loaded from: classes2.dex */
public final enum MessageDialogFeature extends Enum<MessageDialogFeature> implements com.facebook.internal.f {
    private static final /* synthetic */ MessageDialogFeature[] $VALUES = null;
    public static final MessageDialogFeature MESSAGE_DIALOG = null;
    public static final MessageDialogFeature MESSENGER_GENERIC_TEMPLATE = null;
    public static final MessageDialogFeature MESSENGER_MEDIA_TEMPLATE = null;
    public static final MessageDialogFeature MESSENGER_OPEN_GRAPH_MUSIC_TEMPLATE = null;
    public static final MessageDialogFeature PHOTOS = null;
    public static final MessageDialogFeature VIDEO = null;
    private int minVersion;

    static {
        MessageDialogFeature r0 = new MessageDialogFeature("MESSAGE_DIALOG", 0, 20140204);
        MESSAGE_DIALOG = r0;
        MessageDialogFeature r1 = new MessageDialogFeature("PHOTOS", 1, 20140324);
        PHOTOS = r1;
        MessageDialogFeature r3 = new MessageDialogFeature("VIDEO", 2, 20141218);
        VIDEO = r3;
        MessageDialogFeature r5 = new MessageDialogFeature("MESSENGER_GENERIC_TEMPLATE", 3, 20171115);
        MESSENGER_GENERIC_TEMPLATE = r5;
        MessageDialogFeature r7 = new MessageDialogFeature("MESSENGER_OPEN_GRAPH_MUSIC_TEMPLATE", 4, 20171115);
        MESSENGER_OPEN_GRAPH_MUSIC_TEMPLATE = r7;
        MessageDialogFeature r10 = new MessageDialogFeature("MESSENGER_MEDIA_TEMPLATE", 5, 20171115);
        MESSENGER_MEDIA_TEMPLATE = r10;
        $VALUES = new MessageDialogFeature[]{r0, r1, r3, r5, r7, r10};
    }

    private MessageDialogFeature(String r1, int r2, int r3) {
        super(r1, r2);
        this.minVersion = r3;
    }

    public static MessageDialogFeature valueOf(String r1) {
        return (MessageDialogFeature) Enum.valueOf(MessageDialogFeature.class, r1);
    }

    public static MessageDialogFeature[] values() {
        return (MessageDialogFeature[]) $VALUES.clone();
    }

    @Override // com.facebook.internal.f
    public String getAction() {
        return "com.facebook.platform.action.request.MESSAGE_DIALOG";
    }

    @Override // com.facebook.internal.f
    public int getMinVersion() {
        return this.minVersion;
    }
}
