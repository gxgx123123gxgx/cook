// 查询列表接口
const getFoodPage = (params) => {
  return $axios({
    url: '/food/page',
    method: 'get',
    params
  })
}

// 删除接口
const deleteFood = (ids) => {
  return $axios({
    url: '/food',
    method: 'delete',
    params: { ids }
  })
}

// 修改接口
const editFood = (params) => {
  return $axios({
    url: '/food',
    method: 'put',
    data: { ...params }
  })
}

// 新增接口
const addFood = (params) => {
  return $axios({
    url: '/food',
    method: 'post',
    data: { ...params }
  })
}

// 查询详情
const queryFoodById = (id) => {
  return $axios({
    url: `/food/${id}`,
    method: 'get'
  })
}



// 文件down预览
const commonDownload = (params) => {
  return $axios({
    headers: {
      'Content-Type': 'application/x-www-form-urlencoded; charset=UTF-8'
    },
    url: '/common/download',
    method: 'get',
    params
  })
}

// 起售停售---批量起售停售接口
const dishStatusByStatus = (params) => {
  return $axios({
    url: `/food/status/${params.status}`,
    method: 'post',
    params: { ids: params.id }
  })
}