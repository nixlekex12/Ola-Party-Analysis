package com.heytap.mcssdk;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.callback.MessageCallback;
import com.heytap.mcssdk.callback.PushCallback;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.Message;
import com.heytap.mcssdk.utils.LogUtil;
import com.heytap.mcssdk.utils.Utils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class PushParseHelper {
    public PushParseHelper() {
    }

    public static void parseCommandMessage(Context r8, CommandMessage r9, PushManager r10) {
        if (r8 != null) goto L5;
        LogUtil.e("context is null , please check param of parseCommandMessage(2)");
        return;
    L5:
        if (r9 != null) goto L8;
        LogUtil.e("message is null , please check param of parseCommandMessage(2)");
        return;
    L8:
        if (r10 != null) goto L12;
        LogUtil.e("pushManager is null , please check param of parseCommandMessage(2)");
        return;
    L12:
        if (r10.getPushCallback() != null) goto L16;
        LogUtil.e("pushManager.getPushCallback() is null , please check param of parseCommandMessage(2)");
        return;
    L16:
        switch(r9.getCommand()) {
            case 12289: goto L44;
            case 12290: goto L41;
            case 12291: goto L49;
            case 12292: goto L39;
            case 12293: goto L37;
            case 12294: goto L35;
            case 12295: goto L33;
            case 12296: goto L31;
            case 12297: goto L29;
            case 12298: goto L27;
            case 12299: goto L49;
            case 12300: goto L49;
            case 12301: goto L25;
            case 12302: goto L23;
            case 12303: goto L21;
            case 12304: goto L49;
            case 12305: goto L49;
            case 12306: goto L19;
            case 12307: goto L49;
            case 12308: goto L49;
            case 12309: goto L18;
            default: goto L49;
        };
    L18:
        r10.getPushCallback().onGetNotificationStatus(r9.getResponseCode(), Utils.parseInt(r9.getContent()));
        return;
    L19:
        r10.getPushCallback().onGetPushStatus(r9.getResponseCode(), Utils.parseInt(r9.getContent()));
        return;
    L21:
        r10.getPushCallback().onUnsetUserAccounts(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "tags", "accountId", "accountName"));
        return;
    L23:
        r10.getPushCallback().onGetUserAccounts(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "tags", "accountId", "accountName"));
        return;
    L25:
        r10.getPushCallback().onSetUserAccounts(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "tags", "accountId", "accountName"));
        return;
    L27:
        r10.getPushCallback().onSetPushTime(r9.getResponseCode(), r9.getContent());
        return;
    L29:
        r10.getPushCallback().onUnsetTags(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "tags", "tagId", "tagName"));
        return;
    L31:
        r10.getPushCallback().onGetTags(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "tags", "tagId", "tagName"));
        return;
    L33:
        r10.getPushCallback().onSetTags(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "tags", "tagId", "tagName"));
        return;
    L35:
        r10.getPushCallback().onUnsetAliases(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "alias", "aliasId", "aliasName"));
        return;
    L37:
        r10.getPushCallback().onGetAliases(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "alias", "aliasId", "aliasName"));
        return;
    L39:
        r10.getPushCallback().onSetAliases(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "alias", "aliasId", "aliasName"));
        return;
    L41:
        r10.getPushCallback().onUnRegister(r9.getResponseCode());
        return;
    L49:
        return;
    L44:
        if (r9.getResponseCode() != 0) goto L46;
        r10.setRegisterID(r9.getContent());
    L46:
        r10.getPushCallback().onRegister(r9.getResponseCode(), r9.getContent());
    }

    public static void parseCommandMessage(Context r8, CommandMessage r9, PushCallback r10) {
        if (r8 != null) goto L5;
        LogUtil.e("context is null , please check param of parseCommandMessage()");
        return;
    L5:
        if (r9 != null) goto L8;
        LogUtil.e("message is null , please check param of parseCommandMessage()");
        return;
    L8:
        if (r10 != null) goto L12;
        LogUtil.e("callback is null , please check param of parseCommandMessage()");
        return;
    L12:
        switch(r9.getCommand()) {
            case 12289: goto L40;
            case 12290: goto L37;
            case 12291: goto L45;
            case 12292: goto L35;
            case 12293: goto L33;
            case 12294: goto L31;
            case 12295: goto L29;
            case 12296: goto L27;
            case 12297: goto L25;
            case 12298: goto L23;
            case 12299: goto L45;
            case 12300: goto L45;
            case 12301: goto L21;
            case 12302: goto L19;
            case 12303: goto L17;
            case 12304: goto L45;
            case 12305: goto L45;
            case 12306: goto L15;
            case 12307: goto L45;
            case 12308: goto L45;
            case 12309: goto L14;
            default: goto L45;
        };
    L14:
        r10.onGetNotificationStatus(r9.getResponseCode(), Utils.parseInt(r9.getContent()));
        return;
    L15:
        r10.onGetPushStatus(r9.getResponseCode(), Utils.parseInt(r9.getContent()));
        return;
    L17:
        r10.onUnsetUserAccounts(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "tags", "accountId", "accountName"));
        return;
    L19:
        r10.onGetUserAccounts(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "tags", "accountId", "accountName"));
        return;
    L21:
        r10.onSetUserAccounts(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "tags", "accountId", "accountName"));
        return;
    L23:
        r10.onSetPushTime(r9.getResponseCode(), r9.getContent());
        return;
    L25:
        r10.onUnsetTags(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "tags", "tagId", "tagName"));
        return;
    L27:
        r10.onGetTags(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "tags", "tagId", "tagName"));
        return;
    L29:
        r10.onSetTags(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "tags", "tagId", "tagName"));
        return;
    L31:
        r10.onUnsetAliases(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "alias", "aliasId", "aliasName"));
        return;
    L33:
        r10.onGetAliases(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "alias", "aliasId", "aliasName"));
        return;
    L35:
        r10.onSetAliases(r9.getResponseCode(), CommandMessage.parseToSubscribeResultList(r9.getContent(), "alias", "aliasId", "aliasName"));
        return;
    L37:
        r10.onUnRegister(r9.getResponseCode());
        return;
    L45:
        return;
    L40:
        if (r9.getResponseCode() != 0) goto L42;
        PushManager.getInstance().setRegisterID(r9.getContent());
    L42:
        r10.onRegister(r9.getResponseCode(), r9.getContent());
    }

    public static void parseIntent(Context r3, Intent r4, MessageCallback r5) {
        if (r3 != null) goto L6;
        String r6 = "context is null , please check param of parseIntent()";
    L4:
        LogUtil.e(r6);
        return;
    L6:
        if (r4 != null) goto L8;
        r6 = "intent is null , please check param of parseIntent()";
        goto L4
    L8:
        if (r5 != null) goto L10;
        r6 = "callback is null , please check param of parseIntent()";
        goto L4
    L10:
        Iterator<Message> r7 = com.heytap.mcssdk.a.c.a(r3, r4).iterator();
    L12:
        if (r7.hasNext() == false) goto L21;
        Message r0 = r7.next();
        if (r0 == null) goto L12;
        Iterator<com.heytap.mcssdk.b.c> r1 = PushManager.getInstance().getProcessors().iterator();
    L17:
        if (r1.hasNext() == false) goto L12;
        com.heytap.mcssdk.b.c r2 = r1.next();
        if (r2 == null) goto L17;
        r2.a(r3, r0, r5);
        goto L17
    }
}
