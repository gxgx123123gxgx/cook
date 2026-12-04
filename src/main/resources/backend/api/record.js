function getRecordPage (params) {
    return $axios({
        url: '/record/page',
        method: 'get',
        params
    })
}
// 删除接口
const deleteRecord = (id) => {
    return $axios({
        url: '/record',
        method: 'delete',
        params: { id }
    })
}
function getRecordadminPage (params) {
    return $axios({
        url: '/record/adminpage',
        method: 'get',
        params
    })
}