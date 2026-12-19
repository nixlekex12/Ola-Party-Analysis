package org.cocos2dx.lib.js.sep;

import android.os.RemoteException;
import org.cocos2dx.lib.JsEditBoxEventListener;
import org.cocos2dx.lib.js.Cocos2dxEditBox;

/* JADX INFO: loaded from: classes12.dex */
public class MainJsEditBoxEventListener extends JsEditBoxEventListener.Stub {
    public MainJsEditBoxEventListener() {
    }

    @Override // org.cocos2dx.lib.JsEditBoxEventListener
    public void hideEditBox(int r1) throws RemoteException {
        Cocos2dxEditBox.hideNativeJNI(r1);
    }

    @Override // org.cocos2dx.lib.JsEditBoxEventListener
    public void showEditBox(int r1, String r2, int r3, boolean r4, boolean r5, String r6, String r7) throws RemoteException {
        Cocos2dxEditBox.showNativeJNI(r1, r2, r3, r4, r5, r6, r7);
    }
}
