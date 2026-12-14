@echo off
chcp 65001 >nul
title 五子棋 公网隧道
set "CF=C:\Program Files (x86)\cloudflared\cloudflared.exe"
if not exist "%CF%" set "CF=cloudflared"
echo ============================================
echo   五子棋 公网隧道
echo   用法：先运行游戏点【联网对弈】，再双击本文件
echo ============================================
echo.
echo 正在建立隧道，等十几秒，下面会出现一个
echo https://xxxx.trycloudflare.com 的网址。
echo 复制这个网址发给对方，对方用浏览器打开就行。
echo.
echo 注意：网址第一次打开可能要等 1-2 分钟才生效。
echo 关闭本窗口 = 断开隧道。
echo --------------------------------------------
"%CF%" tunnel --url http://127.0.0.1:8080 --no-autoupdate
echo.
echo 隧道已停止。按任意键关闭。
pause >nul
